package io.micronaut.configuration.openapi.docs.generics

import io.micronaut.configuration.openapi.docs.schemas.Pet
import io.micronaut.http.annotation.{Controller, Put}
import io.swagger.v3.oas.annotations.media.Schema

@Controller("/named")
class NamedResponseController:

  // tag::method[]
  @Put("/")
  @Schema(name = "ResponseOfPet")
  def updatePet(pet: Pet): Response[Pet] =
    Response(pet)
  // end::method[]
