package io.micronaut.configuration.openapi.docs
// tag::imports[]
import io.micronaut.runtime.Micronaut
import io.swagger.v3.oas.annotations.OpenAPIDefinition
import io.swagger.v3.oas.annotations.info.{Contact, Info, License}
// end::imports[]
// tag::securityImports[]
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType
import io.swagger.v3.oas.annotations.security.{OAuthFlow, OAuthFlows, OAuthScope, SecurityScheme}
// end::securityImports[]
// tag::excludeImports[]
import io.micronaut.configuration.openapi.docs.exclude.{InternalApi, OldApi}
import io.micronaut.openapi.annotation.OpenAPIExclude
// end::excludeImports[]
// tag::includeImports[]
import io.micronaut.management.endpoint.env.EnvironmentEndpoint
import io.micronaut.openapi.annotation.OpenAPIInclude
import io.micronaut.security.endpoints.{LoginController, LogoutController}
import io.swagger.v3.oas.annotations.security.SecurityRequirement
import io.swagger.v3.oas.annotations.tags.Tag
// end::includeImports[]

// tag::securityScheme[]
@SecurityScheme(
  name = "openid",
  `type` = SecuritySchemeType.OAUTH2,
  scheme = "bearer",
  bearerFormat = "jwt",
  flows = new OAuthFlows(
    authorizationCode = new OAuthFlow(
      authorizationUrl = "https://mycompany.okta.com/oauth2/default/v1/authorize",
      tokenUrl = "https://mycompany.okta.com/oauth2/default/v1/token",
      refreshUrl = "",
      scopes = Array(new OAuthScope(name = "openid", description = "OpenID role"))
    )
  )
)
// end::securityScheme[]
// tag::exclude[]
@OpenAPIExclude(
  // you can specify classes to exclude
  classes = Array(classOf[OldApi], classOf[InternalApi]),
  // or / and you can specify packages to exclude
  packages = Array(
    "io.exclude.package.with.controllers",
    "io.exclude.package.with.controllers2"
  )
)
// end::exclude[]
// tag::include[]
@OpenAPIInclude(
  // you can specify classes to include
  classes = Array(classOf[LoginController[?]], classOf[LogoutController]),
  // or / and you can specify packages to include
  packages = Array(
    "io.different.package.with.controllers",
    "io.different.package.with.controllers2"
  ),
  tags = Array(new Tag(name = "Security"))
)
@OpenAPIInclude(
  classes = Array(classOf[EnvironmentEndpoint]),
  tags = Array(new Tag(name = "Management")),
  security = Array(new SecurityRequirement(name = "openid", scopes = Array("openid")))
)
// end::include[]
// tag::clazz[]
@OpenAPIDefinition(
  info = new Info(
    title = "Hello World",
    version = "0.0",
    description = "My API",
    license = new License(name = "Apache 2.0", url = "https://foo.bar"),
    contact = new Contact(url = "https://gigantic-server.com", name = "Fred", email = "Fred@gigagantic-server.com")
  )
)
class Application

object Application:
  def main(args: Array[String]): Unit =
    Micronaut.run(classOf[Application], args*)
// end::clazz[]
