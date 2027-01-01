package io.micronaut.configuration.openapi.docs.accessors

import io.micronaut.http.annotation.{Controller, Get}

@Controller("/persons")
class PersonController:

  @Get("/{name}")
  def getPerson(name: String): Person = Person(name, 1, 2)
