plugins {
    id("io.micronaut.build.internal.openapi-example-typescript")
}

dependencies {
    // used by the @OpenAPIInclude, @Secured and JAXBElement examples
    implementation(mn.micronaut.http.server)
    implementation(mn.micronaut.management)
    implementation(mnSecurity.micronaut.security)
    implementation(libs.jakarta.xml.bind.api)
}
