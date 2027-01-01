package io.micronaut.configuration.openapi.docs.resolution

// tag::imports[]
import io.swagger.v3.oas.annotations.media.Schema
// end::imports[]

// tag::clazz[]
case class Owner(
  cat: Pet, // <2>
  @Schema(name = "MyPet", description = "This is my pet") dog: Pet // <3>
)
// end::clazz[]
