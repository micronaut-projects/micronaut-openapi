package io.micronaut.openapi.visitor

import io.micronaut.annotation.processing.AggregatingTypeElementVisitorProcessor
import io.micronaut.annotation.processing.TypeElementVisitorProcessor
import io.micronaut.context.env.PropertySourceLoader
import org.yaml.snakeyaml.Yaml
import spock.lang.Specification
import spock.lang.TempDir

import java.nio.file.Files
import java.nio.file.Path
import java.util.concurrent.TimeUnit

class OpenApiEnvironmentLoaderFilterSpec extends Specification {
    @TempDir
    Path dir

    void 'annotation processing environment rejects a discovered property source loader'() {
        given:
        registerLoader(dir, UnexpectedPropertySourceLoader)
        Files.writeString(dir.resolve('application.properties'), 'loader-filter.fixture=loaded\n')
        URL[] urls = ([dir.toUri().toURL()] +
            System.getProperty('micronaut.openapi.test.processor.classpath')
                .split(File.pathSeparator)
                .collect { Path.of(it).toUri().toURL() }) as URL[]
        def isolated = new URLClassLoader(urls, ClassLoader.platformClassLoader)
        def configUtils = isolated.loadClass(ConfigUtils.name)
        def contextType = isolated.loadClass('io.micronaut.inject.visitor.VisitorContext')

        when:
        def environment = configUtils.getMethod('getEnv', contextType).invoke(null, [null] as Object[])

        then:
        environment.getRequiredProperty('loader-filter.fixture', String) == 'loaded'

        cleanup:
        environment?.close()
        isolated?.close()
    }

    void 'OpenAPI loads YAML and properties without running #loader.simpleName'() {
        given:
        def fixture = Files.createDirectory(dir.resolve('fixture'))
        registerLoader(fixture, loader)
        Files.writeString(fixture.resolve('application.yml'), 'micronaut.openapi.expand.fixture-title: Loaded from YAML\n')
        Files.writeString(fixture.resolve('application.properties'), 'micronaut.openapi.expand.fixture-version=1.2.3\n')

        def source = Files.writeString(dir.resolve('ExampleController.java'), '''
            package example;

            import io.micronaut.http.annotation.Controller;
            import io.micronaut.http.annotation.Get;
            import io.swagger.v3.oas.annotations.OpenAPIDefinition;
            import io.swagger.v3.oas.annotations.info.Info;

            @Controller("/example")
            @OpenAPIDefinition(info = @Info(title = "${fixture-title}", version = "${fixture-version}"))
            public class ExampleController {
                @Get
                public String index() {
                    return "example";
                }
            }
        ''')
        def classes = Files.createDirectory(dir.resolve('classes'))
        def specFile = dir.resolve('openapi.yml')
        def classpath = System.getProperty('micronaut.openapi.test.processor.classpath')
        // Add test dependencies needed by the forked Java processor and the built-in YAML loader.
        def processorDependencies = [TypeElementVisitorProcessor, Yaml].collect {
            Path.of(it.protectionDomain.codeSource.location.toURI())
        }
        def processorPath = ([fixture, classpath] + processorDependencies).join(File.pathSeparator)
        def javac = Path.of(System.getProperty('java.home'), 'bin',
            System.getProperty('os.name').startsWith('Windows') ? 'javac.exe' : 'javac')
        def output = dir.resolve('compiler.log')
        def args = [
            '-d', classes.toString(),
            '-classpath', classpath,
            '-processorpath', processorPath,
            '-Amicronaut.environment.enabled=true',
            '-Amicronaut.openapi.config.file.locations=file:' + fixture,
            '-Amicronaut.openapi.target.file=' + specFile,
            '-processor', [TypeElementVisitorProcessor.name, AggregatingTypeElementVisitorProcessor.name].join(','),
            source.toString()
        ]
        def argsFile = Files.writeString(dir.resolve('javac.args'), args.collect {
            '"' + it.replace('\\', '\\\\').replace('"', '\\"') + '"'
        }.join('\n'))

        when:
        // Keep the compiler's classloaders separate from the test runner's classloader.
        def compiler = new ProcessBuilder(javac.toString(), '@' + argsFile)
            .redirectErrorStream(true)
            .redirectOutput(output.toFile())
            .start()

        then:
        compiler.waitFor(30, TimeUnit.SECONDS)
        assert compiler.exitValue() == 0 : Files.readString(output)
        def spec = Files.readString(specFile)
        spec.contains('title: Loaded from YAML')
        spec.contains('version: 1.2.3')

        cleanup:
        compiler?.destroyForcibly()

        where:
        loader << [UnexpectedPropertySourceLoader, UnexpectedPropertySourceLoader.YamlSubclass]
    }

    private static void registerLoader(Path fixture, Class<? extends PropertySourceLoader> loader) {
        def service = fixture.resolve('META-INF/services/' + PropertySourceLoader.name)
        Files.createDirectories(service.parent)
        Files.writeString(service, loader.name + '\n')
    }
}
