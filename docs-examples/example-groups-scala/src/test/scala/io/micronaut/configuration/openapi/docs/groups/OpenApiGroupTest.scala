package io.micronaut.configuration.openapi.docs.groups

import org.junit.jupiter.api.Assertions.{assertEquals, assertFalse, assertTrue}
import org.junit.jupiter.api.Test

class OpenApiGroupTest:

  @Test
  def groupV1(): Unit =
    val openApi = OpenApiSpec.load("public-api-v1-v1-v1.yml")

    assertEquals("Public api v1", openApi.getInfo.getTitle)
    assertEquals("v1", openApi.getInfo.getVersion)
    assertEquals("This is API version 1", openApi.getInfo.getDescription)
    val paths = openApi.getPaths
    assertTrue(paths.containsKey("/save"))
    assertTrue(paths.containsKey("/read/{id}"))
    assertFalse(paths.containsKey("/save/{id}"))

  @Test
  def groupV2(): Unit =
    val openApi = OpenApiSpec.load("public-api-v2-v2-v2.yml")

    assertEquals("Public api v2", openApi.getInfo.getTitle)
    assertEquals("v2", openApi.getInfo.getVersion)
    val paths = openApi.getPaths
    assertTrue(paths.containsKey("/save"))
    assertTrue(paths.containsKey("/save/{id}"))
    assertFalse(paths.containsKey("/read/{id}"))
