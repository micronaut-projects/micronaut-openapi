import { Introspected } from "java:io.micronaut.core.annotation";

@Introspected
export class MyRequest {
    name!: string;
}
