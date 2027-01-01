// tag::imports[]
import { Introspected } from "java:io.micronaut.core.annotation";
import { Schema } from "java:io.swagger.v3.oas.annotations.media";
import type { int } from "micronaut";
import type { PetType } from "./PetType";
// end::imports[]

// tag::clazz[]
@Schema({ name: "MyPet", description: "Pet description" }) // <1>
@Introspected
export class Pet {

    type: PetType | null = null;

    /**
     * The age
     */
    @Schema({ description: "Pet age", maximum: "20" }) // <2>
    age: int = 0;

    @Schema({ description: "Pet name", maxLength: 20 })
    name: string | null = null;
}
// end::clazz[]
