import org.sonarqube.gradle.SonarExtension

plugins {
    id("io.micronaut.build.internal.parent")
}

if (System.getenv("SONAR_TOKEN") != null) {
    // `docs-examples` holds the code samples of the guide. Their tests run in CI, but the projects contribute no
    // JaCoCo report to the aggregate, so Sonar counts every sample line as uncovered. The samples stay
    // in the analysis for issues and duplication, just not for coverage.
    configure<SonarExtension> {
        properties {
            property("sonar.coverage.exclusions", "docs-examples/**")
        }
    }
}
