import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Assertions, Test } from "java:org.junit.jupiter.api";
import { OpenApiSpec } from "./OpenApiSpec";

@MicronautTest({ startApplication: false })
export class OpenApiGroupTest {

    @Test
    groupV1(): void {
        const openApi = OpenApiSpec.load("public-api-v1-v1-v1.yml");

        Assertions.assertEquals("Public api v1", openApi.getInfo().getTitle());
        Assertions.assertEquals("v1", openApi.getInfo().getVersion());
        Assertions.assertEquals("This is API version 1", openApi.getInfo().getDescription());
        const paths = openApi.getPaths();
        Assertions.assertTrue(paths.containsKey("/save"));
        Assertions.assertTrue(paths.containsKey("/read/{id}"));
        Assertions.assertFalse(paths.containsKey("/save/{id}"));
    }

    @Test
    groupV2(): void {
        const openApi = OpenApiSpec.load("public-api-v2-v2-v2.yml");

        Assertions.assertEquals("Public api v2", openApi.getInfo().getTitle());
        Assertions.assertEquals("v2", openApi.getInfo().getVersion());
        const paths = openApi.getPaths();
        Assertions.assertTrue(paths.containsKey("/save"));
        Assertions.assertTrue(paths.containsKey("/save/{id}"));
        Assertions.assertFalse(paths.containsKey("/read/{id}"));
    }
}
