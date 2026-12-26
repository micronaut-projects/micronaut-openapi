package io.micronaut.configuration.openapi.docs.versions

import io.micronaut.openapi.OpenApiUtils
import io.swagger.v3.oas.models.OpenAPI

import scala.util.Using

/** Loads the OpenAPI document generated at compile time into the class output. */
object OpenApiSpec:

  def load(fileName: String): OpenAPI =
    val stream = Option(getClass.getResourceAsStream(s"/META-INF/swagger/$fileName"))
      .getOrElse(throw IllegalStateException(s"Generated OpenAPI document not found: $fileName"))
    Using.resource(stream)(OpenApiUtils.getYamlMapper.readValue(_, classOf[OpenAPI]))
