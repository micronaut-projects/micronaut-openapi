import { Introspected } from "java:io.micronaut.core.annotation";

// tag::clazz[]
@Introspected
export class Response<T> {
    data!: T;
}
// end::clazz[]
