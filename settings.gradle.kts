pluginManagement {
    repositories {
        maven {
            name = providers.gradleProperty("mavenCentralMirrorName").get()
            url = uri(providers.gradleProperty("mavenCentralMirrorUrl").get())
        }
        gradlePluginPortal()
        mavenCentral()
    }
}

dependencyResolutionManagement {
    repositories {
        maven {
            name = providers.gradleProperty("mavenCentralMirrorName").get()
            url = uri(providers.gradleProperty("mavenCentralMirrorUrl").get())
        }
        mavenCentral()
    }
}

plugins {
    id("io.micronaut.build.shared.settings") version "8.4.0"
}
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

rootProject.name = "openapi-parent"

include(
    "docs-examples:example-config-groovy",
    "docs-examples:example-config-java",
    "docs-examples:example-config-kotlin",
    "docs-examples:example-config-python",
    "docs-examples:example-config-typescript",
    "docs-examples:example-groovy",
    "docs-examples:example-groups-groovy",
    "docs-examples:example-groups-java",
    "docs-examples:example-groups-kotlin",
    "docs-examples:example-groups-python",
    "docs-examples:example-groups-typescript",
    "docs-examples:example-java",
    "docs-examples:example-kotlin",
    "docs-examples:example-kotlin-kapt",
    "docs-examples:example-kotlin-ksp",
    "docs-examples:example-python",
    "docs-examples:example-typescript",
    "docs-examples:example-versions-groovy",
    "docs-examples:example-versions-java",
    "docs-examples:example-versions-kotlin",
    "docs-examples:example-versions-python",
    "docs-examples:example-versions-typescript",
    "openapi",
    "openapi-adoc",
    "openapi-annotations",
    "openapi-bom",
    "openapi-common",
    "openapi-jackson",
    "openapi-generator",
    "test-suite-client-generator-java",
    "test-suite-client-generator-kotlin-kapt",
    "test-suite-client-generator-kotlin-ksp",
    "test-suite-generator-util",
    "test-suite-jaxrs-java",
    "test-suite-server-generator-java",
    "test-suite-server-generator-kotlin-kapt",
    "test-suite-server-generator-kotlin-ksp",
    "test-suite-spring-java",
    "test-suite-spring-kotlin-kapt",
    "test-suite-spring-kotlin-ksp",
)

micronautBuild {
    useStandardizedProjectNames = true
    importMicronautCatalog()
    importMicronautCatalog("micronaut-security")
    importMicronautCatalog("micronaut-views")
    importMicronautCatalog("micronaut-serde")
    importMicronautCatalog("micronaut-rxjava3")
    importMicronautCatalog("micronaut-reactor")
    importMicronautCatalog("micronaut-groovy")
    importMicronautCatalog("micronaut-validation")
    importMicronautCatalog("micronaut-data")
    importMicronautCatalog("micronaut-kotlin")
    importMicronautCatalog("micronaut-session")
    importMicronautCatalog("micronaut-jaxrs")
    importMicronautCatalog("micronaut-grpc")
    importMicronautCatalog("micronaut-spring")
    // until Micronaut Core 5.4.0 is released
    requiresDevelopmentVersion("micronaut-core", "claude/typescript-spike-tsc-api")
}
