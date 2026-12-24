import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Assertions, Test } from "java:org.junit.jupiter.api";
import { OpenApiSpec } from "./OpenApiSpec";

@MicronautTest({ startApplication: false })
export class OpenApiExtraSchemaTest {

    @Test
    extraSchemasAreAdded(): void {
        const schemas = OpenApiSpec.load().getComponents().getSchemas();

        Assertions.assertTrue(schemas.containsKey("UnusedSchema"));
        Assertions.assertTrue(schemas.containsKey("UnusedModel1"));
        Assertions.assertTrue(schemas.containsKey("ExtraModel"));
        Assertions.assertFalse(schemas.containsKey("ExcludedModel"));
        Assertions.assertFalse(schemas.containsKey("ExcludedByPackage"));
    }
}
