package io.micronaut.configuration.openapi.docs.config

// tag::imports[]
import io.micronaut.runtime.Micronaut
import io.swagger.v3.oas.annotations.OpenAPIDefinition
import io.swagger.v3.oas.annotations.info.{Contact, Info, License}
// end::imports[]

// tag::clazz[]
@OpenAPIDefinition(
  info = new Info(
    title = "${my.api.title}",
    version = "${api.version}",
    description = "${openapi.description}",
    license = new License(name = "Apache 2.0", url = "https://foo.bar"),
    contact = new Contact(url = "https://gigantic-server.com", name = "Fred", email = "Fred@gigagantic-server.com")
  )
)
class Application

object Application:
  def main(args: Array[String]): Unit =
    Micronaut.run(classOf[Application], args*)
// end::clazz[]
