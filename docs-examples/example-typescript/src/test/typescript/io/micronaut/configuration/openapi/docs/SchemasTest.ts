import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { BigDecimal } from "java:java.math";
import { List } from "java:java.util";
import { Assertions, Test } from "java:org.junit.jupiter.api";
import { OpenApiSpec } from "./OpenApiSpec";

@MicronautTest({ startApplication: false })
export class SchemasTest {

    @Test
    schemaAnnotationCustomizesThePojo(): void {
        const schemas = OpenApiSpec.load().getComponents().getSchemas();

        const pet = schemas.get("MyPet")!;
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

        const annotated = openApi.getPaths().get("/pets").getPost();
        Assertions.assertEquals("#/components/schemas/MyPet",
            annotated.getRequestBody().getContent().get("application/json").getSchema().get$ref());

        // ExternalPet has no schema annotation: the name and the description are those of @MyAnn
        const external = openApi.getPaths().get("/pets/external").getPost();
        Assertions.assertEquals("#/components/schemas/MyPet_1",
            external.getRequestBody().getContent().get("application/json").getSchema().get$ref());
        const schema = openApi.getComponents().getSchemas().get("MyPet_1")!;
        Assertions.assertEquals("Pet description", schema.getDescription());
        Assertions.assertTrue(schema.getProperties().containsKey("nickname"));
    }

    @Test
    genericsAreIncludedInTheSchemaName(): void {
        const openApi = OpenApiSpec.load();

        const response = openApi.getPaths().get("/").getPut().getResponses().get("200");
        Assertions.assertEquals("#/components/schemas/Response_Pet_", response.getContent().get("application/json").getSchema().get$ref());
        const schema = openApi.getComponents().getSchemas().get("Response_Pet_")!;
        Assertions.assertEquals("#/components/schemas/MyPet", schema.getProperties().get("result")!.get$ref());
    }

    @Test
    schemaNameCanBeChanged(): void {
        const openApi = OpenApiSpec.load();

        const response = openApi.getPaths().get("/named").getPut().getResponses().get("200");
        Assertions.assertEquals("#/components/schemas/ResponseOfPet", response.getContent().get("application/json").getSchema().get$ref());
        Assertions.assertTrue(openApi.getComponents().getSchemas().containsKey("ResponseOfPet"));
    }
}
