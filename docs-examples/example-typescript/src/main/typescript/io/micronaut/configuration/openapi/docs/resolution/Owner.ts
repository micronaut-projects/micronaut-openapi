// tag::imports[]
import { Introspected } from "java:io.micronaut.core.annotation";
import { Schema } from "java:io.swagger.v3.oas.annotations.media";
import { Pet } from "./Pet";
// end::imports[]

// tag::clazz[]
@Introspected
export class Owner {

    cat!: Pet; // <2>

    @Schema({ name: "MyPet", description: "This is my pet" }) // <3>
    dog!: Pet;
}
// end::clazz[]
