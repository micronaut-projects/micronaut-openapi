// tag::imports[]
import { Introspected } from "java:io.micronaut.core.annotation";
import type { int } from "micronaut";
// end::imports[]

// tag::clazz[]
@Introspected
export class Person {
    constructor(public name: string, public debtValue: int, public totalGoals: int) {
    }
}
// end::clazz[]
