import { Introspected } from "java:io.micronaut.core.annotation";

// tag::clazz[]
@Introspected
export class MyJaxbElement3 {
    type!: string;
    value!: string;
}
// end::clazz[]
