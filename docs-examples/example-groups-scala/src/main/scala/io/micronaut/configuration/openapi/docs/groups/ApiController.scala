package io.micronaut.configuration.openapi.docs.groups

// tag::imports[]
import io.micronaut.http.annotation.{Controller, Get, Post}
import io.micronaut.openapi.annotation.OpenAPIGroup
// end::imports[]

// tag::clazz[]
@Controller
class ApiController:

  @OpenAPIGroup(exclude = Array("v2"))
  @Get("/read/{id}")
  def read(id: String): String = "OK!"

  @OpenAPIGroup(Array("v2"))
  @Post("/save/{id}")
  def save2(id: String, body: Object): String = "OK!"

  @OpenAPIGroup(Array("v1", "v2"))
  @Post("/save")
  def save(body: Object): String = "OK!"
// end::clazz[]
