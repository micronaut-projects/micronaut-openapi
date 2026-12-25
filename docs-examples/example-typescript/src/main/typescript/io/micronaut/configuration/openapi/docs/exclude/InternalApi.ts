import { Controller, Get } from "java:io.micronaut.http.annotation";

@Controller("/internal")
export class InternalApi {

    @Get
    index(): string {
        return "internal";
    }
}
