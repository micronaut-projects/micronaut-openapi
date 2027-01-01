import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { List } from "java:java.util";
import { Assertions, Test } from "java:org.junit.jupiter.api";
import { OpenApiSpec } from "./OpenApiSpec";

@MicronautTest({ startApplication: false })
export class SwaggerAnnotationsTest {

    @Test
    swaggerAnnotationsTakePrecedence(): void {
        const operation = OpenApiSpec.load().getPaths().get("/greetings/{name}").getGet();

        Assertions.assertEquals(List.of("greeting"), operation.getTags());
        Assertions.assertEquals("Greets a person", operation.getSummary());
        Assertions.assertEquals("A friendly greeting is returned", operation.getDescription());
        Assertions.assertEquals("greetings", operation.getOperationId());
        const parameter = operation.getParameters().get(0);
        Assertions.assertEquals("name", parameter.getName());
        Assertions.assertEquals("path", parameter.getIn());
        Assertions.assertEquals("The name of the person", parameter.getDescription());
        Assertions.assertTrue(parameter.getRequired());
        Assertions.assertEquals(1, parameter.getSchema().getMinLength());
        Assertions.assertEquals("string", parameter.getSchema().getType());
        const responses = operation.getResponses();
        Assertions.assertEquals("string", responses.get("200").getContent().get("text/plain").getSchema().getType());
        Assertions.assertEquals("Invalid Name Supplied", responses.get("400").getDescription());
        Assertions.assertEquals("Person not found", responses.get("404").getDescription());
    }
}
