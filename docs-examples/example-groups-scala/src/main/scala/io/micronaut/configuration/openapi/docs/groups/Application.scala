package io.micronaut.configuration.openapi.docs.groups

// tag::imports[]
import io.micronaut.openapi.annotation.OpenAPIGroupInfo
import io.micronaut.runtime.Micronaut
import io.swagger.v3.oas.annotations.OpenAPIDefinition
import io.swagger.v3.oas.annotations.info.{Contact, Info, License}
// end::imports[]

// tag::clazz[]
@OpenAPIGroupInfo(
  names = Array("v1"),
  info = new OpenAPIDefinition(
    info = new Info(
      title = "Public api v1",
      version = "v1",
      description = "This is API version 1",
      license = new License(name = "Apache 2.0", url = "https://foo.bar"),
      contact = new Contact(url = "https://gigantic-server.com", name = "Fred", email = "Fred@gigagantic-server.com")
    )
  )
)
@OpenAPIGroupInfo(
  names = Array("v2"),
  info = new OpenAPIDefinition(
    info = new Info(
      title = "Public api v2",
      version = "v2",
      description = "This is API version 2",
      license = new License(name = "Apache 2.0", url = "https://foo.bar"),
      contact = new Contact(url = "https://gigantic-server.com", name = "Fred", email = "Fred@gigagantic-server.com")
    )
  )
)
@OpenAPIDefinition(
  info = new Info(
    title = "Private api",
    version = "${service.version}",
    description = "This is API version 2",
    license = new License(name = "Apache 2.0", url = "https://foo.bar"),
    contact = new Contact(url = "https://gigantic-server.com", name = "Fred", email = "Fred@gigagantic-server.com")
  )
)
class Application

object Application:
  def main(args: Array[String]): Unit =
    Micronaut.run(classOf[Application], args*)
// end::clazz[]
