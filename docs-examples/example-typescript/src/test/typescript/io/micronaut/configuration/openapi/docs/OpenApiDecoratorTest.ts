import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Assertions, Test } from "java:org.junit.jupiter.api";
import { OpenApiSpec } from "./OpenApiSpec";

@MicronautTest({ startApplication: false })
export class OpenApiDecoratorTest {

    @Test
    operationIdsArePrefixedAndSuffixed(): void {
        const paths = OpenApiSpec.load().getPaths();

        Assertions.assertEquals("cats-save-suffix", paths.get("/cats").getPost().getOperationId());
        Assertions.assertEquals("cats-get-suffix", paths.get("/cats/{id}").getGet().getOperationId());
        Assertions.assertEquals("dogs-save", paths.get("/dogs").getPost().getOperationId());
        Assertions.assertEquals("dogs-get", paths.get("/dogs/{id}").getGet().getOperationId());
    }
}
