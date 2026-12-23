package io.micronaut.configuration.openapi.docs.versions

import io.swagger.v3.oas.models.PathItem.HttpMethod
import io.swagger.v3.oas.models.parameters.Parameter
import org.junit.jupiter.api.Assertions.{assertEquals, assertFalse, assertTrue}
import org.junit.jupiter.api.Test

import java.util.List as JList

class VersionedControllerTest:

  @Test
  def version1(): Unit =
    val paths = OpenApiSpec.load("service-1.0.0-1.yml").getPaths

    val common = paths.get("/versioned/common").getPost
    assertEquals("common", common.getOperationId)
    assertVersionParameter(common.getParameters.get(0))
    val hello = paths.get("/versioned/hello").getGet
    assertEquals("helloV1", hello.getOperationId)
    assertVersionParameter(hello.getParameters.get(0))
    assertFalse(paths.get("/versioned/hello").readOperationsMap.containsKey(HttpMethod.POST))

  @Test
  def version2(): Unit =
    val openApi = OpenApiSpec.load("service-1.0.0-2.yml")
    val paths = openApi.getPaths

    assertEquals("common", paths.get("/versioned/common").getPost.getOperationId)
    val hello = paths.get("/versioned/hello").getPost
    assertEquals("helloV2", hello.getOperationId)
    assertVersionParameter(hello.getParameters.get(0))
    val body = hello.getRequestBody.getContent.get("application/json").getSchema
    val userDtoRef = body.getProperties.get("userDto").get$ref
    assertTrue(userDtoRef.endsWith("UserDto"))
    val userDto = openApi.getComponents.getSchemas.get(userDtoRef.stripPrefix("#/components/schemas/"))
    // the parameters of a case class are required
    assertEquals(JList.of("address", "age", "name", "secondName"), userDto.getRequired)
    assertEquals(JList.of("name", "age", "secondName", "address"), JList.copyOf(userDto.getProperties.keySet))
    assertFalse(paths.get("/versioned/hello").readOperationsMap.containsKey(HttpMethod.GET))

  private def assertVersionParameter(parameter: Parameter): Unit =
    assertEquals("version", parameter.getName)
    assertEquals("query", parameter.getIn)
    assertEquals("API version", parameter.getDescription)
    assertEquals("string", parameter.getSchema.getType)
