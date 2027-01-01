import { Controller, Get } from "java:io.micronaut.http.annotation";
import { Person } from "./Person";

@Controller("/persons")
export class PersonController {

    @Get("/{name}")
    getPerson(name: string): Person {
        return new Person(name, 1, 2);
    }
}
