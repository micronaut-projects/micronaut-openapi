package io.micronaut.configuration.openapi.docs.config

// tag::imports[]
import io.micronaut.http.annotation.{Controller, Get, Post}
// end::imports[]

// tag::clazz[]
/** User main operations. */
@Controller
class UserOperationsController:

  @Get("/read/{id}")
  def read(id: String): String = "OK!"

  @Post("/save/{id}")
  def save2(id: String, body: Object): String = "OK!"

  @Post("/save")
  def save(body: Object): String = "OK!"
// end::clazz[]
