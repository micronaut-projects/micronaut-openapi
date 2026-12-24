import { Body, Controller, Get, Post } from "java:io.micronaut.http.annotation";
import { MyAnn } from "./MyAnn";
import { Pet } from "./Pet";

@Controller("/pets")
export class PetController {

    @Get("/{name}")
    getPet(name: string): Pet {
        const pet = new Pet();
        pet.name = name;
        return pet;
    }

    @Post
    savePet(@Body @MyAnn pet: Pet): Pet {
        return pet;
    }
}
