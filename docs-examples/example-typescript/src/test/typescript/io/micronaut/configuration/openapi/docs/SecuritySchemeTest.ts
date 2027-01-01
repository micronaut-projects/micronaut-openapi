import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { SecurityScheme } from "java:io.swagger.v3.oas.models.security";
import { List } from "java:java.util";
import { Assertions, Test } from "java:org.junit.jupiter.api";
import { OpenApiSpec } from "./OpenApiSpec";

@MicronautTest({ startApplication: false })
export class SecuritySchemeTest {

    @Test
    oauth2SecurityScheme(): void {
        const openApi = OpenApiSpec.load();

        const scheme = openApi.getComponents().getSecuritySchemes().get("openid")!;
        Assertions.assertEquals(SecurityScheme.Type.OAUTH2, scheme.getType());
        const flow = scheme.getFlows().getAuthorizationCode();
        Assertions.assertEquals("https://mycompany.okta.com/oauth2/default/v1/authorize", flow.getAuthorizationUrl());
        Assertions.assertEquals("https://mycompany.okta.com/oauth2/default/v1/token", flow.getTokenUrl());
        Assertions.assertEquals("OpenID role", flow.getScopes().get("openid"));
    }

    @Test
    securityRequirementOnTheController(): void {
        const operation = OpenApiSpec.load().getPaths().get("/").getGet();

        Assertions.assertEquals(List.of("openid"), operation.getSecurity().get(0).get("openid"));
    }
}
