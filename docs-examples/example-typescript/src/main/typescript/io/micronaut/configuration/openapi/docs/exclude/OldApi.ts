import { Controller, Get } from "java:io.micronaut.http.annotation";

@Controller("/old")
export class OldApi {

    @Get
    index(): string {
        return "old";
    }
}
