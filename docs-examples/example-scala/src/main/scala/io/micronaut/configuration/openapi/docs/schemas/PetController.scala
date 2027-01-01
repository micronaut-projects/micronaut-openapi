package io.micronaut.configuration.openapi.docs.schemas

import io.micronaut.http.annotation.{Body, Controller, Get, Post}

@Controller("/pets")
class PetController:

  @Get("/{name}")
  def getPet(name: String): Pet = Pet(PetType.DOG, 1, name)

  @Post
  def savePet(@Body @MyAnn pet: Pet): Pet = pet
