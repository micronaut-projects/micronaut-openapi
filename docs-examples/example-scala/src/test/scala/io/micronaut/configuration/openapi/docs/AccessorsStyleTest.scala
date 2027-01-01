package io.micronaut.configuration.openapi.docs

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

import java.util.List as JList

class AccessorsStyleTest:

  @Test
  def caseClassPropertiesAreDetected(): Unit =
    val person = OpenApiSpec.load().getComponents.getSchemas.get("Person")

    assertEquals(JList.of("name", "debtValue", "totalGoals"), JList.copyOf(person.getProperties.keySet))
    assertEquals("string", person.getProperties.get("name").getType)
    assertEquals("integer", person.getProperties.get("debtValue").getType)
    assertEquals("integer", person.getProperties.get("totalGoals").getType)
