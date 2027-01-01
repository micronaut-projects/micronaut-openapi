import { Introspected } from "java:io.micronaut.core.annotation";

/** Has no `@Schema` of its own, as a class of a library: what the schema says comes from `@MyAnn` on the parameter. */
@Introspected
export class ExternalPet {

    nickname: string | null = null;
}
