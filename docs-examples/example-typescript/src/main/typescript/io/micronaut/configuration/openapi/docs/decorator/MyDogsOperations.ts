import { Controller } from "java:io.micronaut.http.annotation";
import { OpenAPIDecorator } from "java:io.micronaut.openapi.annotation";
import { Api } from "./Api";
import type { MyRequest } from "./MyRequest";
import type { MyResponse } from "./MyResponse";

// tag::clazz[]
@OpenAPIDecorator("dogs-")
@Controller("/dogs")
export abstract class MyDogsOperations extends Api<MyRequest, MyResponse> {
}
// end::clazz[]
