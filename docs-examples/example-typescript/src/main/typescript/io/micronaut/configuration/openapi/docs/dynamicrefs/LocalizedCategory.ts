import { Introspected } from "java:io.micronaut.core.annotation";
import { BaseCategory } from "./BaseCategory";

// tag::clazz[]
@Introspected
export class LocalizedCategory extends BaseCategory {
    displayName!: string;
    locale!: string;
}
// end::clazz[]
