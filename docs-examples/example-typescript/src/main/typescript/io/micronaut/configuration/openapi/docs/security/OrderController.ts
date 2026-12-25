// tag::imports[]
import { Controller, Get } from "java:io.micronaut.http.annotation";
import { Secured } from "java:io.micronaut.security.annotation";
import { SecurityRule } from "java:io.micronaut.security.rules";
import { SecurityRequirement } from "java:io.swagger.v3.oas.annotations.security";
// end::imports[]

// tag::clazz[]
@Controller
@Secured(SecurityRule.IS_AUTHENTICATED)
export class OrderController {

    @Get
    @SecurityRequirement({ name: "openid", scopes: "openid" })
    index(): string {
        return "Example Response";
    }
}
// end::clazz[]
