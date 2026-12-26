package io.micronaut.configuration.openapi.docs.controllers.annotations

// tag::imports[]
import io.micronaut.http.MediaType
import io.micronaut.http.annotation.{Controller, Get}
import io.swagger.v3.oas.annotations.{Operation, Parameter}
import io.swagger.v3.oas.annotations.media.{Content, Schema}
import io.swagger.v3.oas.annotations.responses.{ApiResponse, ApiResponses}
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.constraints.NotBlank
import reactor.core.publisher.Mono

// end::imports[]
// tag::clazz[]
@Controller
class HelloController:

  /** @param name The person's name
    * @return The greeting message
    */
  @Get(uri = "/greetings/{name}", produces = Array(MediaType.TEXT_PLAIN))
  @Operation(
    summary = "Greets a person",
    description = "A friendly greeting is returned"
  )
  @ApiResponses(
    Array(
      new ApiResponse(
        content = Array(new Content(mediaType = "text/plain", schema = new Schema(`type` = "string")))
      ),
      new ApiResponse(responseCode = "400", description = "Invalid Name Supplied"),
      new ApiResponse(responseCode = "404", description = "Person not found")
    )
  )
  @Tag(name = "greeting")
  def greetings(
    @Parameter(description = "The name of the person") @NotBlank name: String
  ): Mono[String] =
    Mono.just(s"Hello $name, How are you doing?")
// end::clazz[]
