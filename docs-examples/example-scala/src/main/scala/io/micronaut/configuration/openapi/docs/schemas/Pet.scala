package io.micronaut.configuration.openapi.docs.schemas

// tag::imports[]
import io.swagger.v3.oas.annotations.media.Schema
// end::imports[]

// tag::clazz[]
@Schema(name = "MyPet", description = "Pet description") // <1>
case class Pet(
  `type`: PetType,
  @Schema(description = "Pet age", maximum = "20") age: Int, // <2>
  @Schema(description = "Pet name", maxLength = 20) name: String
)
// end::clazz[]
