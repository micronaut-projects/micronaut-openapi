// tag::imports[]
import { Controller, Get, Post } from "java:io.micronaut.http.annotation";
// end::imports[]

// tag::clazz[]
/**
 * User main operations.
 */
@Controller
export class UserOperationsController {

    @Get("/read/{id}")
    read(id: string): string {
        return "OK!";
    }

    @Post("/save/{id}")
    save2(id: string, body: any): string {
        return "OK!";
    }

    @Post("/save")
    save(body: any): string {
        return "OK!";
    }
}
// end::clazz[]
