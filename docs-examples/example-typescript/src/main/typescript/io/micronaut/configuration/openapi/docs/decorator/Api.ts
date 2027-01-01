import { Body, Get, Post } from "java:io.micronaut.http.annotation";
import { provided } from "micronaut";

export abstract class Api<Req, Resp> {

    @Get("/{id}")
    get(id: string): Resp {
        return provided();
    }

    @Post
    save(@Body request: Req): Resp {
        return provided();
    }
}
