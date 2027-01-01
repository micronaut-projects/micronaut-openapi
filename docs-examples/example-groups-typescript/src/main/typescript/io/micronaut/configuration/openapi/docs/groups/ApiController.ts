// tag::imports[]
import { Controller, Get, Post } from "java:io.micronaut.http.annotation";
import { OpenAPIGroup } from "java:io.micronaut.openapi.annotation";
// end::imports[]

// tag::clazz[]
@Controller
export class ApiController {

    @OpenAPIGroup({ exclude: "v2" })
    @Get("/read/{id}")
    read(id: string): string {
        return "OK!";
    }

    @OpenAPIGroup("v2")
    @Post("/save/{id}")
    save2(id: string, body: any): string {
        return "OK!";
    }

    @OpenAPIGroup(["v1", "v2"])
    @Post("/save")
    save(body: any): string {
        return "OK!";
    }
}
// end::clazz[]
