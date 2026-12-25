import { ClassPathResourceLoader } from "java:io.micronaut.core.io.scan";
import { OpenApiUtils } from "java:io.micronaut.openapi";
import { OpenAPI } from "java:io.swagger.v3.oas.models";

/**
 * Loads the OpenAPI document generated at compile time into the class output.
 */
export class OpenApiSpec {

    static load(fileName: string = "hello-world-0.0.yml"): OpenAPI {
        const stream = ClassPathResourceLoader.defaultLoader(null).getResourceAsStream(`META-INF/swagger/${fileName}`);
        if (stream.isEmpty()) {
            throw new Error(`Generated OpenAPI document not found: ${fileName}`);
        }
        return OpenApiUtils.getYamlMapper().readValue(stream.get(), OpenAPI);
    }
}
