// tag::imports[]
import { MediaType } from "java:io.micronaut.http";
import { Controller, Get } from "java:io.micronaut.http.annotation";
// end::imports[]

// tag::clazz[]
@Controller
export class HelloController {

    /**
     * @param name The person's name
     * @returns The greeting
     */
    @Get({ uri: "/hello/{name}", produces: MediaType.TEXT_PLAIN })
    async index(name: string): Promise<string> {
        return `Hello ${name}!`;
    }
}
// end::clazz[]
