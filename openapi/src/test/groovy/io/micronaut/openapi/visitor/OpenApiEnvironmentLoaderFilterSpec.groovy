package io.micronaut.openapi.visitor

import io.micronaut.context.env.PropertySourceLoader
import spock.lang.Specification
import spock.lang.TempDir

import javax.tools.DiagnosticCollector
import javax.tools.JavaFileObject
import javax.tools.StandardLocation
import javax.tools.ToolProvider
import java.nio.file.Files
import java.nio.file.Path

class OpenApiEnvironmentLoaderFilterSpec extends Specification {
    @TempDir
    Path dir

    void 'OpenAPI loads YAML and properties without running discovered property source loaders'() {
        given:
        def fixture = Files.createDirectory(dir.resolve('fixture'))
        def service = fixture.resolve('META-INF/services/' + PropertySourceLoader.name)
        Files.createDirectories(service.parent)
        Files.writeString(service, UnexpectedPropertySourceLoader.name + '\n')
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
        def compiler = ToolProvider.systemJavaCompiler
        def diagnostics = new DiagnosticCollector<JavaFileObject>()
        def classpath = System.getProperty('java.class.path').split(File.pathSeparator).collect { Path.of(it) }

        when:
        try (def files = compiler.getStandardFileManager(diagnostics, null, null)) {
            files.setLocationFromPaths(StandardLocation.CLASS_OUTPUT, [classes])
            files.setLocationFromPaths(StandardLocation.CLASS_PATH, classpath)
            files.setLocationFromPaths(StandardLocation.ANNOTATION_PROCESSOR_PATH, [fixture] + classpath)
            def options = [
                '-Amicronaut.environment.enabled=true',
                '-Amicronaut.openapi.config.file.locations=file:' + fixture,
                '-Amicronaut.openapi.target.file=' + specFile,
                '-processor', 'io.micronaut.annotation.processing.TypeElementVisitorProcessor,' +
                    'io.micronaut.annotation.processing.AggregatingTypeElementVisitorProcessor'
            ]
            assert compiler.getTask(null, files, diagnostics, options, null,
                files.getJavaFileObjectsFromPaths([source])).call(): diagnostics.diagnostics.join('\n')
        }

        then:
        def spec = Files.readString(specFile)
        spec.contains('title: Loaded from YAML')
        spec.contains('version: 1.2.3')
    }
}
