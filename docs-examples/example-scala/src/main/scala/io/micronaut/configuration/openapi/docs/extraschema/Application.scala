package io.micronaut.configuration.openapi.docs.extraschema

// tag::imports[]
import io.micronaut.openapi.annotation.OpenAPIExtraSchema
// end::imports[]

// tag::clazz[]
@OpenAPIExtraSchema(
  // classes to add
  classes = Array(classOf[UnusedModel1]),
  // excluded classes, which marked with `@OpenAPIExtraSchema` annotation
  excludeClasses = Array(classOf[ExcludedModel]),
  // exclude classes by packages
  excludePackages = Array("io.micronaut.configuration.openapi.docs.extraschema.exclude"),
  // include classes by packages
  packages = Array("io.micronaut.configuration.openapi.docs.extraschema.extra")
)
class Application
// end::clazz[]
