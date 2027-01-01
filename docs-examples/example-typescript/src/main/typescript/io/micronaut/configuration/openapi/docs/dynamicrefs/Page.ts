import { Introspected } from "java:io.micronaut.core.annotation";
import type { int } from "micronaut";

// tag::clazz[]
@Introspected
export class Page<T> {
    items!: T[];
    total!: int;
}
// end::clazz[]
