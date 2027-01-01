import { Introspected } from "java:io.micronaut.core.annotation";

@Introspected
export class MyResponse {
    name!: string;
}
