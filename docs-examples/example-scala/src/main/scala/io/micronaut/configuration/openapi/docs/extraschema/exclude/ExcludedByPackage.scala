package io.micronaut.configuration.openapi.docs.extraschema.exclude

import io.micronaut.openapi.annotation.OpenAPIExtraSchema

@OpenAPIExtraSchema
case class ExcludedByPackage(field1: String)
