package io.micronaut.configuration.openapi.docs.naming

// tag::imports[]
import io.swagger.v3.oas.annotations.media.Schema
// end::imports[]

// tag::clazz[]
case class Owner(
  @Schema(description = "Pet that is a bird") bird: Pet, // <2>
  @Schema(description = "Pet that is a cat") cat: Pet, // <3>
  @Schema(name = "Dog", description = "Pet that is a dog") dog: Pet // <4>
)
// end::clazz[]
