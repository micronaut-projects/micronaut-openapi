package io.micronaut.configuration.openapi.docs.extraschema

// tag::imports[]
import io.micronaut.openapi.annotation.OpenAPIExtraSchema
// end::imports[]

// tag::clazz[]
@OpenAPIExtraSchema
case class UnusedSchema(field1: String)
// end::clazz[]
