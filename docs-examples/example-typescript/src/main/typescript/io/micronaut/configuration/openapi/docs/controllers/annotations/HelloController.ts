// tag::imports[]
import { MediaType } from "java:io.micronaut.http";
import { Controller, Get } from "java:io.micronaut.http.annotation";
import { Operation, Parameter } from "java:io.swagger.v3.oas.annotations";
import { Content, Schema } from "java:io.swagger.v3.oas.annotations.media";
import { ApiResponse } from "java:io.swagger.v3.oas.annotations.responses";
import { Tag } from "java:io.swagger.v3.oas.annotations.tags";
import { NotBlank } from "java:jakarta.validation.constraints";
// end::imports[]

// tag::clazz[]
@Controller
export class HelloController {

    /**
     * @param name The person's name
     * @returns The greeting message
     */
    @Get({ uri: "/greetings/{name}", produces: MediaType.TEXT_PLAIN })
    @Operation({
        summary: "Greets a person",
        description: "A friendly greeting is returned"
    })
    @ApiResponse({
        content: Content({
            mediaType: "text/plain",
            schema: Schema({ type: "string" })
        })
    })
    @ApiResponse({ responseCode: "400", description: "Invalid Name Supplied" })
    @ApiResponse({ responseCode: "404", description: "Person not found" })
    @Tag({ name: "greeting" })
    async greetings(@Parameter({ description: "The name of the person" }) @NotBlank name: string): Promise<string> {
        return `Hello ${name}, How are you doing?`;
    }
}
// end::clazz[]
