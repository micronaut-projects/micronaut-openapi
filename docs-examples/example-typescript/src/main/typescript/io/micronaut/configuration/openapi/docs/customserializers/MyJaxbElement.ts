import { Introspected } from "java:io.micronaut.core.annotation";

// tag::clazz[]
// if you want to use generic from fields with type JAXBElement<T>
@Introspected
export class MyJaxbElement<T> {
    type!: string;
    value!: T;
}
// end::clazz[]
