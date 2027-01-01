// tag::imports[]
import { Introspected } from "java:io.micronaut.core.annotation";
import { Schema } from "java:io.swagger.v3.oas.annotations.media";
import { Pet } from "./Pet";
// end::imports[]

// tag::clazz[]
@Introspected
export class Owner {

    @Schema({ description: "Pet that is a bird" }) // <2>
    bird!: Pet;

    @Schema({ description: "Pet that is a cat" }) // <3>
    cat!: Pet;

    @Schema({ name: "Dog", description: "Pet that is a dog" }) // <4>
    dog!: Pet;
}
// end::clazz[]
