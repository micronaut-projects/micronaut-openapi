import { Introspected } from "java:io.micronaut.core.annotation";

// tag::clazz[]
@Introspected
export class Response<T> {
    result!: T;
}
// end::clazz[]
