plugins {
    id("io.micronaut.build.internal.openapi-example-base")
    id("io.micronaut.build.internal.typescript")
}

val mn = versionCatalogs.named("mn")
val mnValidation = versionCatalogs.named("mnValidation")
val mnLogging = versionCatalogs.named("mnLogging")

dependencies {
    // The annotation processors of the TypeScript sources
    "typescriptCompiler"(mnValidation.findLibrary("micronaut-validation").get())
    "typescriptCompiler"(project(":micronaut-openapi"))

    implementation("io.micronaut:micronaut-context-typescript")
    implementation(project(":micronaut-openapi-annotations"))
    implementation(mn.findLibrary("micronaut-http").get())
    implementation(mn.findLibrary("micronaut-runtime").get())
    implementation(mnValidation.findLibrary("validation").get())

    runtimeOnly(mnLogging.findLibrary("logback-classic").get())
}

// The OpenAPI visitor finds openapi.properties and application.yml through the project directory, which is passed
// explicitly like in the other languages (see the Java convention plugin).
micronautBuild {
    typescript {
        compilerArgs.add("-Amicronaut.openapi.project.dir=$projectDir")
    }
}
