plugins {
    id("io.micronaut.build.internal.openapi-example-typescript")
}

dependencies {
    // application.yml is read at compile time, which needs a YAML parser on the classpath of the compile tool
    typescriptCompiler(mn.snakeyaml)
}
