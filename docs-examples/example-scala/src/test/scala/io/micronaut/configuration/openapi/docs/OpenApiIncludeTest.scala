package io.micronaut.configuration.openapi.docs

import org.junit.jupiter.api.Assertions.{assertEquals, assertNotNull}
import org.junit.jupiter.api.Test

import java.util.List as JList

class OpenApiIncludeTest:

  @Test
  def compiledControllersAreIncluded(): Unit =
    val paths = OpenApiSpec.load().getPaths

    val login = paths.get("/login").getPost
    assertEquals(JList.of("Security"), login.getTags)
    assertNotNull(paths.get("/logout"))
