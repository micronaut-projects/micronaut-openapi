import org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL

tasks.withType(Test::class) {
    useJUnitPlatform()
    testLogging {
        exceptionFormat = FULL
    }
}
