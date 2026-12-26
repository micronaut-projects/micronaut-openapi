package io.micronaut.configuration.openapi.docs

import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Test

class OpenApiExcludeTest:

  @Test
  def excludedControllersAreNotDocumented(): Unit =
    val paths = OpenApiSpec.load().getPaths

    assertFalse(paths.containsKey("/old"))
    assertFalse(paths.containsKey("/internal"))
