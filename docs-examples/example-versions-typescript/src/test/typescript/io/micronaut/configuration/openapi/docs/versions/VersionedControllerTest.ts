import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { PathItem } from "java:io.swagger.v3.oas.models";
import type { Parameter } from "java:io.swagger.v3.oas.models.parameters";
import { List } from "java:java.util";
import { Assertions, Test } from "java:org.junit.jupiter.api";
import { OpenApiSpec } from "./OpenApiSpec";

@MicronautTest({ startApplication: false })
export class VersionedControllerTest {

    @Test
    version1(): void {
        const openApi = OpenApiSpec.load("service-1.0.0-1.yml");

        const common = openApi.getPaths().get("/versioned/common").getPost();
        Assertions.assertEquals("common", common.getOperationId());
        VersionedControllerTest.assertVersionParameter(common.getParameters().get(0));
        const hello = openApi.getPaths().get("/versioned/hello").getGet();
        Assertions.assertEquals("helloV1", hello.getOperationId());
        VersionedControllerTest.assertVersionParameter(hello.getParameters().get(0));
        Assertions.assertFalse(openApi.getPaths().get("/versioned/hello").readOperationsMap().containsKey(PathItem.HttpMethod.POST));
    }

    @Test
    version2(): void {
        const openApi = OpenApiSpec.load("service-1.0.0-2.yml");

        const common = openApi.getPaths().get("/versioned/common").getPost();
        Assertions.assertEquals("common", common.getOperationId());
        const hello = openApi.getPaths().get("/versioned/hello").getPost();
        Assertions.assertEquals("helloV2", hello.getOperationId());
        VersionedControllerTest.assertVersionParameter(hello.getParameters().get(0));
        const body = hello.getRequestBody().getContent().get("application/json").getSchema();
        const userDtoRef = body.getProperties().get("userDto")!.get$ref();
        Assertions.assertTrue(userDtoRef.endsWith("UserDto"));
        const userDto = openApi.getComponents().getSchemas().get(userDtoRef.substring("#/components/schemas/".length))!;
        Assertions.assertEquals(List.of("address"), userDto.getRequired());
        Assertions.assertEquals(List.of("name", "age", "secondName", "address"), List.copyOf(userDto.getProperties().keySet()));
        Assertions.assertFalse(openApi.getPaths().get("/versioned/hello").readOperationsMap().containsKey(PathItem.HttpMethod.GET));
    }

    private static assertVersionParameter(parameter: Parameter): void {
        Assertions.assertEquals("version", parameter.getName());
        Assertions.assertEquals("query", parameter.getIn());
        Assertions.assertEquals("API version", parameter.getDescription());
        Assertions.assertEquals("string", parameter.getSchema().getType());
    }
}
