package io.micronaut.configuration.openapi.docs.versions

// tag::imports[]
import jakarta.validation.constraints.NotNull
// end::imports[]

// tag::clazz[]
case class UserDto(
  name: String,
  age: Int,
  secondName: String,
  @NotNull address: String
)
// end::clazz[]
