package io.micronaut.configuration.openapi.docs

import io.swagger.v3.oas.models.OpenAPI
import org.junit.jupiter.api.Assertions.{assertEquals, assertNotNull, assertTrue}
import org.junit.jupiter.api.Test

import java.math.BigDecimal
import java.util.List as JList

class SchemasTest:

  private val SchemaPrefix = "#/components/schemas/"

  /** Toy and Pet both get the name MyPet, so one of the two schemas has a number at the end. */
  private def requestSchemaName(openApi: OpenAPI, path: String): String =
    openApi.getPaths.get(path).getPost.getRequestBody.getContent.get("application/json").getSchema
      .get$ref.stripPrefix(SchemaPrefix)

  @Test
  def schemaAnnotationCustomizesThePojo(): Unit =
    val openApi = OpenApiSpec.load()
    val schemas = openApi.getComponents.getSchemas

    val pet = schemas.get(requestSchemaName(openApi, "/pets"))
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
    val schemaName = requestSchemaName(OpenApiSpec.load(), "/pets")

    assertTrue(schemaName.startsWith("MyPet"), schemaName)

  @Test
  def metaAnnotationNamesTheSchemaOfATypeWithoutItsOwn(): Unit =
    val openApi = OpenApiSpec.load()

    val schemaName = requestSchemaName(openApi, "/toys")
    assertTrue(schemaName.startsWith("MyPet"), schemaName)
    val toy = openApi.getComponents.getSchemas.get(schemaName)
    assertEquals("Pet description", toy.getDescription)
    assertTrue(toy.getProperties.containsKey("kind"))

  @Test
  def genericsAreIncludedInTheSchemaName(): Unit =
    val openApi = OpenApiSpec.load()

    val response = openApi.getPaths.get("/").getPut.getResponses.get("200")
    assertEquals("#/components/schemas/Response_Pet_", response.getContent.get("application/json").getSchema.get$ref)
    val schema = openApi.getComponents.getSchemas.get("Response_Pet_")
    assertEquals(SchemaPrefix + requestSchemaName(openApi, "/pets"), schema.getProperties.get("result").get$ref)

  @Test
  def schemaNameCanBeChanged(): Unit =
    val openApi = OpenApiSpec.load()

    val response = openApi.getPaths.get("/named").getPut.getResponses.get("200")
    assertEquals("#/components/schemas/ResponseOfPet", response.getContent.get("application/json").getSchema.get$ref)
    assertTrue(openApi.getComponents.getSchemas.containsKey("ResponseOfPet"))
