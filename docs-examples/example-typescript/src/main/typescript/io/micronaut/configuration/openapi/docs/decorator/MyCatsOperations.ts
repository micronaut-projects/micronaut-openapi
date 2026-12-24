// tag::imports[]
import { Controller } from "java:io.micronaut.http.annotation";
import { OpenAPIDecorator } from "java:io.micronaut.openapi.annotation";
import { Api } from "./Api";
import type { MyRequest } from "./MyRequest";
import type { MyResponse } from "./MyResponse";
// end::imports[]

// tag::clazz[]
@OpenAPIDecorator({ opIdPrefix: "cats-", opIdSuffix: "-suffix" })
@Controller("/cats")
export abstract class MyCatsOperations extends Api<MyRequest, MyResponse> {
}
// end::clazz[]
