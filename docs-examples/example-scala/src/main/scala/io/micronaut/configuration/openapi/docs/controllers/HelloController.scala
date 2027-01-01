package io.micronaut.configuration.openapi.docs.controllers

// tag::imports[]
import io.micronaut.http.MediaType
import io.micronaut.http.annotation.{Controller, Get}
import reactor.core.publisher.Mono

// end::imports[]
// tag::clazz[]
@Controller
class HelloController:

  /** @param name The person's name
    * @return The greeting
    */
  @Get(uri = "/hello/{name}", produces = Array(MediaType.TEXT_PLAIN))
  def index(name: String): Mono[String] =
    Mono.just(s"Hello $name!")
// end::clazz[]
