package io.micronaut.configuration.openapi.docs

import io.swagger.v3.oas.models.security.SecurityScheme
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

import java.util.List as JList

class SecuritySchemeTest:

  @Test
  def oauth2SecurityScheme(): Unit =
    val scheme = OpenApiSpec.load().getComponents.getSecuritySchemes.get("openid")

    assertEquals(SecurityScheme.Type.OAUTH2, scheme.getType)
    val flow = scheme.getFlows.getAuthorizationCode
    assertEquals("https://mycompany.okta.com/oauth2/default/v1/authorize", flow.getAuthorizationUrl)
    assertEquals("https://mycompany.okta.com/oauth2/default/v1/token", flow.getTokenUrl)
    assertEquals("OpenID role", flow.getScopes.get("openid"))

  @Test
  def securityRequirementOnTheController(): Unit =
    val operation = OpenApiSpec.load().getPaths.get("/").getGet

    assertEquals(JList.of("openid"), operation.getSecurity.get(0).get("openid"))
