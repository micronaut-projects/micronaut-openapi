plugins {
    id("io.micronaut.build.internal.openapi-example-base")
    scala
}

val libs = versionCatalogs.named("libs")
val mn = versionCatalogs.named("mn")
val mnValidation = versionCatalogs.named("mnValidation")
val mnLogging = versionCatalogs.named("mnLogging")

val scalaLibraryVersion = libs.findVersion("scala").get().requiredVersion
val micronautScalaVersion = libs.findVersion("micronaut-scala").get().requiredVersion

dependencies {
    // The compiler plugin does the work of the annotation processor. It is published once per full Scala version.
    scalaCompilerPlugins("io.micronaut.scala:micronaut-inject-scala_$scalaLibraryVersion:$micronautScalaVersion")

    // The compiler plugin loads the OpenAPI visitor from the compile classpath, not from an annotation processor path
    compileOnly(project(":micronaut-openapi"))
    compileOnly(project(":micronaut-openapi-annotations"))

    implementation(libs.findLibrary("scala3-library").get())
    implementation(mn.findLibrary("micronaut-http").get())
    implementation(mn.findLibrary("micronaut-runtime").get())
    implementation(mn.findLibrary("reactor").get())
    implementation(mnValidation.findLibrary("validation").get())

    runtimeOnly(libs.findLibrary("micronaut-runtime-scala").get())
    runtimeOnly(mnLogging.findLibrary("logback-classic").get())
}

// The OpenAPI visitor is found through META-INF/services, which is in its jar but not in its classes directory
configurations.compileClasspath {
    attributes {
        attribute(LibraryElements.LIBRARY_ELEMENTS_ATTRIBUTE, objects.named(LibraryElements.JAR))
    }
}

// Gradle derives the compiler from the scala3-library on the classpath, and the compiler plugin only works with the
// Scala version it was built for, so no dependency may change that version. The zinc configuration holds the
// incremental compiler of Gradle, which needs Scala 2.13.
configurations.configureEach {
    if (name != "zinc") {
        resolutionStrategy.eachDependency {
            if (requested.group == "org.scala-lang") {
                useVersion(scalaLibraryVersion)
                because("the Micronaut compiler plugin only works with the Scala version it was built for")
            }
        }
    }
}

tasks.withType<ScalaCompile>().configureEach {
    // The document covers all classes, so a compilation of only the changed ones would write an incomplete document
    scalaCompileOptions.isForce = true
    // The OpenAPI visitor reads these files itself, so Gradle does not know about them
    inputs.files("openapi.properties", "src/main/resources/application.properties")
        .withPropertyName("openApiConfiguration")
        .withPathSensitivity(PathSensitivity.RELATIVE)
    scalaCompileOptions.additionalParameters.addAll(
        listOf(
            // Without this Gradle asks for Java 8 bytecode, which Scala 3.9 rejects
            "-release:25",
            // the project directory is passed explicitly, see the Java convention plugin
            "-P:micronaut-scala:micronaut.openapi.project.dir=$projectDir"
        )
    )
    // The compiler plugin uses the javax.lang.model API, which the compiler process does not always load by itself
    scalaCompileOptions.forkOptions.jvmArgs = listOf("--add-modules=java.compiler")
}
