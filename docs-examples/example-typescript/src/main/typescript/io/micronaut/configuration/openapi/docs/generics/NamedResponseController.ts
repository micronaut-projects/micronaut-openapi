import { Controller, Put } from "java:io.micronaut.http.annotation";
import { Schema } from "java:io.swagger.v3.oas.annotations.media";
import type { Pet } from "../schemas/Pet";
import { Response } from "./Response";

@Controller("/named")
export class NamedResponseController {

    // tag::method[]
    @Put("/")
    @Schema({ name: "ResponseOfPet" })
    updatePet(pet: Pet): Response<Pet> {
        const response = new Response<Pet>();
        response.result = pet;
        return response;
    }
    // end::method[]
}
