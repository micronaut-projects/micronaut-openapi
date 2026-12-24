// tag::imports[]
import { Micronaut } from "java:io.micronaut.runtime";
import { OpenAPIDefinition } from "java:io.swagger.v3.oas.annotations";
import { Contact, Info, License } from "java:io.swagger.v3.oas.annotations.info";
// end::imports[]
// tag::securityImports[]
import { SecuritySchemeType } from "java:io.swagger.v3.oas.annotations.enums";
import { OAuthFlow, OAuthFlows, OAuthScope, SecurityScheme } from "java:io.swagger.v3.oas.annotations.security";
// end::securityImports[]
// tag::excludeImports[]
import { OpenAPIExclude } from "java:io.micronaut.openapi.annotation";
import { InternalApi } from "./exclude/InternalApi";
import { OldApi } from "./exclude/OldApi";
// end::excludeImports[]
// tag::includeImports[]
import { EnvironmentEndpoint } from "java:io.micronaut.management.endpoint.env";
import { OpenAPIInclude } from "java:io.micronaut.openapi.annotation";
import { LoginController, LogoutController } from "java:io.micronaut.security.endpoints";
import { SecurityRequirement } from "java:io.swagger.v3.oas.annotations.security";
import { Tag } from "java:io.swagger.v3.oas.annotations.tags";
// end::includeImports[]

// tag::securityScheme[]
@SecurityScheme({
    name: "openid",
    type: SecuritySchemeType.OAUTH2,
    scheme: "bearer",
    bearerFormat: "jwt",
    flows: OAuthFlows({
        authorizationCode: OAuthFlow({
            authorizationUrl: "https://mycompany.okta.com/oauth2/default/v1/authorize",
            tokenUrl: "https://mycompany.okta.com/oauth2/default/v1/token",
            refreshUrl: "",
            scopes: OAuthScope({ name: "openid", description: "OpenID role" })
        })
    })
})
// end::securityScheme[]
// tag::exclude[]
@OpenAPIExclude({
    // you can specify classes to exclude
    classes: [
        OldApi,
        InternalApi
    ],
    // or / and you can specify packages to exclude
    packages: [
        "io.exclude.package.with.controllers",
        "io.exclude.package.with.controllers2"
    ]
})
// end::exclude[]
// tag::include[]
@OpenAPIInclude({
    // you can specify classes to include
    classes: [
        LoginController,
        LogoutController
    ],
    // or / and you can specify packages to include
    packages: [
        "io.different.package.with.controllers",
        "io.different.package.with.controllers2"
    ],
    tags: Tag({ name: "Security" })
})
@OpenAPIInclude({
    classes: EnvironmentEndpoint,
    tags: Tag({ name: "Management" }),
    security: SecurityRequirement({ name: "BEARER", scopes: ["ADMIN"] })
})
// end::include[]
// tag::clazz[]
@OpenAPIDefinition({
    info: Info({
        title: "Hello World",
        version: "0.0",
        description: "My API",
        license: License({ name: "Apache 2.0", url: "https://foo.bar" }),
        contact: Contact({ url: "https://gigantic-server.com", name: "Fred", email: "Fred@gigagantic-server.com" })
    })
})
export class Application {

    static main(args: string[]): void {
        Micronaut.run(Application, ...args);
    }
}
// end::clazz[]
