// tag::imports[]
import { Introspected } from "java:io.micronaut.core.annotation";
import { NotNull } from "java:jakarta.validation.constraints";
import type { int } from "micronaut";
// end::imports[]

// tag::clazz[]
@Introspected
export class UserDto {
    name: string | null = null;
    age: int = 0;
    secondName: string | null = null;
    @NotNull
    address!: string;
}
// end::clazz[]
