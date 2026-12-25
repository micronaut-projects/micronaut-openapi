import { Controller, Put } from "java:io.micronaut.http.annotation";
import type { Pet } from "../schemas/Pet";
import { Response } from "./Response";

// tag::clazz[]
@Controller
export class MyController {

    @Put("/")
    updatePet(pet: Pet): Response<Pet> {
        const response = new Response<Pet>();
        response.result = pet;
        return response;
    }
}
// end::clazz[]
