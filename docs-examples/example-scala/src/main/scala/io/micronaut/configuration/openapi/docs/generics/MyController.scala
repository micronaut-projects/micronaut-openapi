package io.micronaut.configuration.openapi.docs.generics

import io.micronaut.configuration.openapi.docs.schemas.Pet
import io.micronaut.http.annotation.{Controller, Put}

// tag::clazz[]
@Controller
class MyController:

  @Put("/")
  def updatePet(pet: Pet): Response[Pet] =
    Response(pet)
// end::clazz[]
