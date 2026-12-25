// tag::imports[]
import { Introspected } from "java:io.micronaut.core.annotation";
import { Schema } from "java:io.swagger.v3.oas.annotations.media";
// end::imports[]

// tag::clazz[]
@Schema({ description: "A pet" }) // <1>
@Introspected
export class Pet {
}
// end::clazz[]
