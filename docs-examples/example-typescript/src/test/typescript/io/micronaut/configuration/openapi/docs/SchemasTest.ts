import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { OpenAPI } from "java:io.swagger.v3.oas.models";
import { BigDecimal } from "java:java.math";
import { List } from "java:java.util";
import { Assertions, Test } from "java:org.junit.jupiter.api";
import { OpenApiSpec } from "./OpenApiSpec";

const SCHEMAS = "#/components/schemas/";

// Pet and ExternalPet both get the name MyPet, and either of the two can be the one with a suffix
function bodyRef(openApi: OpenAPI, path: string): string {
    return openApi.getPaths().get(path).getPost()
        .getRequestBody().getContent().get("application/json").getSchema().get$ref();
}

@MicronautTest({ startApplication: false })
export class SchemasTest {

    @Test
    schemaAnnotationCustomizesThePojo(): void {
        const openApi = OpenApiSpec.load();
        const schemas = openApi.getComponents().getSchemas();

        const pet = schemas.get(bodyRef(openApi, "/pets").substring(SCHEMAS.length))!;
        Assertions.assertNotNull(pet);
        Assertions.assertEquals("Pet description", pet.getDescription());
        const age = pet.getProperties().get("age")!;
        Assertions.assertEquals("Pet age", age.getDescription());
        Assertions.assertEquals(new BigDecimal("20"), age.getMaximum());
        const name = pet.getProperties().get("name")!;
        Assertions.assertEquals("Pet name", name.getDescription());
        Assertions.assertEquals(20, name.getMaxLength());
        const petType = schemas.get("PetType")!;
        Assertions.assertEquals("string", petType.getType());
        Assertions.assertEquals(List.of("DOG", "CAT"), petType.getEnum());
    }

    @Test
    metaAnnotationAppliesTheSchema(): void {
        const openApi = OpenApiSpec.load();

        const refs = [bodyRef(openApi, "/pets"), bodyRef(openApi, "/pets/external")].sort();
        Assertions.assertEquals(`${SCHEMAS}MyPet,${SCHEMAS}MyPet_1`, refs.join(","));

        for (const [path, property] of [["/pets", "age"], ["/pets/external", "nickname"]]) {
            const ref = bodyRef(openApi, path);
            const schema = openApi.getComponents().getSchemas().get(ref.substring(SCHEMAS.length))!;
            Assertions.assertEquals("Pet description", schema.getDescription());
            Assertions.assertTrue(schema.getProperties().containsKey(property), ref);
        }
    }

    @Test
    genericsAreIncludedInTheSchemaName(): void {
        const openApi = OpenApiSpec.load();

        const response = openApi.getPaths().get("/").getPut().getResponses().get("200");
        Assertions.assertEquals("#/components/schemas/Response_Pet_", response.getContent().get("application/json").getSchema().get$ref());
        const schema = openApi.getComponents().getSchemas().get("Response_Pet_")!;
        Assertions.assertEquals(bodyRef(openApi, "/pets"), schema.getProperties().get("result")!.get$ref());
    }

    @Test
    schemaNameCanBeChanged(): void {
        const openApi = OpenApiSpec.load();

        const response = openApi.getPaths().get("/named").getPut().getResponses().get("200");
        Assertions.assertEquals("#/components/schemas/ResponseOfPet", response.getContent().get("application/json").getSchema().get$ref());
        Assertions.assertTrue(openApi.getComponents().getSchemas().containsKey("ResponseOfPet"));
    }
}
