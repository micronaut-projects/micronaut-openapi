package io.micronaut.configuration.openapi.docs.exclude

import io.micronaut.http.annotation.{Controller, Get}

@Controller("/internal")
class InternalApi:

  @Get
  def index(): String = "internal"
