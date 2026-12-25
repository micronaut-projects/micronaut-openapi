import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Assertions, Test } from "java:org.junit.jupiter.api";
import { OpenApiSpec } from "./OpenApiSpec";

@MicronautTest({ startApplication: false })
export class HelloControllerTest {

    @Test
    openApiDefinition(): void {
        const openApi = OpenApiSpec.load();

        const info = openApi.getInfo();
        Assertions.assertEquals("Hello World", info.getTitle());
        Assertions.assertEquals("My API", info.getDescription());
        Assertions.assertEquals("0.0", info.getVersion());
        Assertions.assertEquals("Fred", info.getContact().getName());
        Assertions.assertEquals("https://gigantic-server.com", info.getContact().getUrl());
        Assertions.assertEquals("Fred@gigagantic-server.com", info.getContact().getEmail());
        Assertions.assertEquals("Apache 2.0", info.getLicense().getName());
        Assertions.assertEquals("https://foo.bar", info.getLicense().getUrl());
    }

    @Test
    javadocFillsTheDescriptions(): void {
        const operation = OpenApiSpec.load().getPaths().get("/hello/{name}").getGet();

        Assertions.assertTrue(operation.getOperationId().startsWith("index"));
        const parameter = operation.getParameters().get(0);
        Assertions.assertEquals("name", parameter.getName());
        Assertions.assertEquals("path", parameter.getIn());
        Assertions.assertEquals("The person's name", parameter.getDescription());
        Assertions.assertTrue(parameter.getRequired());
        Assertions.assertEquals("string", parameter.getSchema().getType());
        const response = operation.getResponses().get("200");
        Assertions.assertEquals("The greeting", response.getDescription());
        Assertions.assertEquals("string", response.getContent().get("text/plain").getSchema().getType());
    }
}
