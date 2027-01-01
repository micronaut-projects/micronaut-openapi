import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Assertions, Test } from "java:org.junit.jupiter.api";
import { OpenApiSpec } from "./OpenApiSpec";

@MicronautTest({ startApplication: false })
export class OpenApiExcludeTest {

    @Test
    excludedControllersAreNotDocumented(): void {
        const paths = OpenApiSpec.load().getPaths();

        Assertions.assertFalse(paths.containsKey("/old"));
        Assertions.assertFalse(paths.containsKey("/internal"));
    }
}
