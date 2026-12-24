import { Introspected } from "java:io.micronaut.core.annotation";

// tag::clazz[]
@Introspected
export class BaseCategory {
    children!: BaseCategory[];
}
// end::clazz[]
