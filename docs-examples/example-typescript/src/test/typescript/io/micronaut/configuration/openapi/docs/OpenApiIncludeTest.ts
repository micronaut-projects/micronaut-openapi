import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { List } from "java:java.util";
import { Assertions, Test } from "java:org.junit.jupiter.api";
import { OpenApiSpec } from "./OpenApiSpec";

@MicronautTest({ startApplication: false })
export class OpenApiIncludeTest {

    @Test
    compiledControllersAreIncluded(): void {
        const paths = OpenApiSpec.load().getPaths();

        const login = paths.get("/login").getPost();
        Assertions.assertEquals(List.of("Security"), login.getTags());
        Assertions.assertNotNull(paths.get("/logout"));
        const env = paths.get("/env").getGet();
        Assertions.assertEquals(List.of("Management"), env.getTags());
        Assertions.assertEquals(List.of("ADMIN"), env.getSecurity().get(0).get("BEARER"));
    }
}
