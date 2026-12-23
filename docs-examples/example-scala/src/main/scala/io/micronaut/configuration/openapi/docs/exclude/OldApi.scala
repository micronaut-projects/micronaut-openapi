package io.micronaut.configuration.openapi.docs.exclude

import io.micronaut.http.annotation.{Controller, Get}

@Controller("/old")
class OldApi:

  @Get
  def index(): String = "old"
