package io.micronaut.configuration.openapi.docs

import spock.lang.Specification

class OpenApiIncludeSpec extends Specification {

    void "compiled controllers are included"() {
        when:
        def openApi = OpenApiSpec.load()
        def paths = openApi.paths
        def login = paths["/login"].post
        def env = paths["/env"].get
        def scheme = openApi.components.securitySchemes["openid"]

        then:
        login.tags == ["Security"]
        paths["/logout"]
        env.tags == ["Management"]
        env.security[0]["openid"] == ["openid"]
        scheme
        scheme.flows.authorizationCode.scopes["openid"]
    }
}
