package io.micronaut.configuration.openapi.docs.versions

// tag::imports[]
import io.micronaut.core.version.annotation.Version
import io.micronaut.http.annotation.{Controller, Get, Post}
// end::imports[]

// tag::clazz[]
@Controller("/versioned")
class VersionedController:

  @Version("1")
  @Get("/hello")
  def helloV1(): String = "helloV1"

  @Version("2")
  @Post("/hello")
  def helloV2(userDto: UserDto): String = "helloV2"

  @Post("/common")
  def common(): String = "common"
// end::clazz[]
