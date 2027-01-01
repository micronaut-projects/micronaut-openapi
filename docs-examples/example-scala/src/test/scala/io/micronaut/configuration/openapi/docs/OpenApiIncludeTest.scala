package io.micronaut.configuration.openapi.docs

import org.junit.jupiter.api.Assertions.{assertEquals, assertNotNull}
import org.junit.jupiter.api.Test

import java.util.List as JList

class OpenApiIncludeTest:

  @Test
  def compiledControllersAreIncluded(): Unit =
    val openApi = OpenApiSpec.load()
    val paths = openApi.getPaths

    val login = paths.get("/login").getPost
    assertEquals(JList.of("Security"), login.getTags)
    assertNotNull(paths.get("/logout"))
    val env = paths.get("/env").getGet
    assertEquals(JList.of("Management"), env.getTags)
    assertEquals(JList.of("openid"), env.getSecurity.get(0).get("openid"))
    val scheme = openApi.getComponents.getSecuritySchemes.get("openid")
    assertNotNull(scheme)
    assertNotNull(scheme.getFlows.getAuthorizationCode.getScopes.get("openid"))
