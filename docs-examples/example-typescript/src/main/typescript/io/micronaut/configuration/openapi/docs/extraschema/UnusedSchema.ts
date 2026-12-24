// tag::imports[]
import { Introspected } from "java:io.micronaut.core.annotation";
import { OpenAPIExtraSchema } from "java:io.micronaut.openapi.annotation";
// end::imports[]

// tag::clazz[]
@OpenAPIExtraSchema()
@Introspected
export class UnusedSchema {
    field1!: string;
}
// end::clazz[]
