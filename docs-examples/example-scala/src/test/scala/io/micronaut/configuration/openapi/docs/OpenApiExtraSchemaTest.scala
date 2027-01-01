package io.micronaut.configuration.openapi.docs

import org.junit.jupiter.api.Assertions.{assertFalse, assertTrue}
import org.junit.jupiter.api.Test

class OpenApiExtraSchemaTest:

  @Test
  def extraSchemasAreAdded(): Unit =
    val schemas = OpenApiSpec.load().getComponents.getSchemas

    assertTrue(schemas.containsKey("UnusedSchema"))
    assertTrue(schemas.containsKey("UnusedModel1"))
    assertTrue(schemas.containsKey("ExtraModel"))
    assertFalse(schemas.containsKey("ExcludedModel"))
    assertFalse(schemas.containsKey("ExcludedByPackage"))
