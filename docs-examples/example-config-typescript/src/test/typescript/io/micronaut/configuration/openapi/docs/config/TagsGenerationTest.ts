import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { List } from "java:java.util";
import { Assertions, Test } from "java:org.junit.jupiter.api";
import { OpenApiSpec } from "./OpenApiSpec";

@MicronautTest({ startApplication: false })
export class TagsGenerationTest {

    @Test
    tagsAreGeneratedFromTheClassName(): void {
        const openApi = OpenApiSpec.load("hello-world-v1.1.yml");

        const tag = openApi.getTags().get(0);
        Assertions.assertEquals("user-operations", tag.getName());
        Assertions.assertEquals("User main operations.", tag.getDescription());
        const paths = openApi.getPaths();
        Assertions.assertEquals(List.of("user-operations"), paths.get("/read/{id}").getGet().getTags());
        Assertions.assertEquals("read", paths.get("/read/{id}").getGet().getOperationId());
        Assertions.assertEquals(List.of("user-operations"), paths.get("/save/{id}").getPost().getTags());
        Assertions.assertEquals("save2", paths.get("/save/{id}").getPost().getOperationId());
        Assertions.assertEquals(List.of("user-operations"), paths.get("/save").getPost().getTags());
        Assertions.assertEquals("save", paths.get("/save").getPost().getOperationId());
    }
}
