// tag::imports[]
import { Version } from "java:io.micronaut.core.version.annotation";
import { Controller, Get, Post } from "java:io.micronaut.http.annotation";
import type { UserDto } from "./UserDto";
// end::imports[]

// tag::clazz[]
@Controller("/versioned")
export class VersionedController {

    @Version("1")
    @Get("/hello")
    helloV1(): string {
        return "helloV1";
    }

    @Version("2")
    @Post("/hello")
    helloV2(userDto: UserDto): string {
        return "helloV2";
    }

    @Post("/common")
    common(): string | null {
        return null;
    }
}
// end::clazz[]
