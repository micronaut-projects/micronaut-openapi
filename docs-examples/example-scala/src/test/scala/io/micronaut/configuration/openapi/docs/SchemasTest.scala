package io.micronaut.configuration.openapi.docs

import org.junit.jupiter.api.Assertions.{assertEquals, assertNotNull, assertTrue}
import org.junit.jupiter.api.Test

import java.math.BigDecimal
import java.util.List as JList

class SchemasTest:

  @Test
  def schemaAnnotationCustomizesThePojo(): Unit =
    val schemas = OpenApiSpec.load().getComponents.getSchemas

    val pet = schemas.get("MyPet")
    assertNotNull(pet)
    assertEquals("Pet description", pet.getDescription)
    val age = pet.getProperties.get("age")
    assertEquals("Pet age", age.getDescription)
    assertEquals(BigDecimal("20"), age.getMaximum)
    val name = pet.getProperties.get("name")
    assertEquals("Pet name", name.getDescription)
    assertEquals(20, name.getMaxLength)
    val petType = schemas.get("PetType")
    assertEquals("string", petType.getType)
    assertEquals(JList.of("DOG", "CAT"), petType.getEnum)

  @Test
  def metaAnnotationAppliesTheSchema(): Unit =
    val operation = OpenApiSpec.load().getPaths.get("/pets").getPost

    val schema = operation.getRequestBody.getContent.get("application/json").getSchema
    assertEquals("#/components/schemas/MyPet", schema.get$ref)

  @Test
  def metaAnnotationNamesTheSchemaOfATypeWithoutItsOwn(): Unit =
    val openApi = OpenApiSpec.load()

    // the name MyPet is taken by the Pet schema, so this one gets a number
    val schema = openApi.getPaths.get("/toys").getPost.getRequestBody.getContent.get("application/json").getSchema
    assertEquals("#/components/schemas/MyPet_1", schema.get$ref)
    val toy = openApi.getComponents.getSchemas.get("MyPet_1")
    assertEquals("Pet description", toy.getDescription)
    assertTrue(toy.getProperties.containsKey("kind"))

  @Test
  def genericsAreIncludedInTheSchemaName(): Unit =
    val openApi = OpenApiSpec.load()

    val response = openApi.getPaths.get("/").getPut.getResponses.get("200")
    assertEquals("#/components/schemas/Response_Pet_", response.getContent.get("application/json").getSchema.get$ref)
    val schema = openApi.getComponents.getSchemas.get("Response_Pet_")
    assertEquals("#/components/schemas/MyPet", schema.getProperties.get("result").get$ref)

  @Test
  def schemaNameCanBeChanged(): Unit =
    val openApi = OpenApiSpec.load()

    val response = openApi.getPaths.get("/named").getPut.getResponses.get("200")
    assertEquals("#/components/schemas/ResponseOfPet", response.getContent.get("application/json").getSchema.get$ref)
    assertTrue(openApi.getComponents.getSchemas.containsKey("ResponseOfPet"))
