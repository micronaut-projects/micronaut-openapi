package io.micronaut.configuration.openapi.docs.extraschema

import io.micronaut.openapi.annotation.OpenAPIExtraSchema

@OpenAPIExtraSchema
case class ExcludedModel(field1: String)
