import { Introspected } from "java:io.micronaut.core.annotation";
import { OpenAPIExtraSchema } from "java:io.micronaut.openapi.annotation";

@OpenAPIExtraSchema()
@Introspected
export class ExcludedModel {
    field1!: string;
}
