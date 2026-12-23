package io.micronaut.configuration.openapi.docs.security

// tag::imports[]
import io.micronaut.http.annotation.{Controller, Get}
import io.micronaut.security.annotation.Secured
import io.micronaut.security.rules.SecurityRule
import io.swagger.v3.oas.annotations.security.SecurityRequirement
// end::imports[]

// tag::clazz[]
@Controller
@Secured(Array(SecurityRule.IS_AUTHENTICATED))
class OrderController:

  @Get
  @SecurityRequirement(name = "openid", scopes = Array("openid"))
  def index(): String = "Example Response"
// end::clazz[]
