import { Introspected } from "java:io.micronaut.core.annotation";

// tag::clazz[]
@Introspected
export class MyJaxbElement2 {
    type!: string;
    values!: string[];
}
// end::clazz[]
