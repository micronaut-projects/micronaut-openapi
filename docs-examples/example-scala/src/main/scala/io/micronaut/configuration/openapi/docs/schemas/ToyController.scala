package io.micronaut.configuration.openapi.docs.schemas

import io.micronaut.http.annotation.{Body, Controller, Post}
import io.micronaut.serde.annotation.Serdeable

/** Uses the meta-annotation on a type without its own schema, so only the meta-annotation can name the schema. */
@Controller("/toys")
class ToyController:

  @Post
  def saveToy(@Body @MyAnn toy: Toy): String = toy.kind

@Serdeable
case class Toy(kind: String)
