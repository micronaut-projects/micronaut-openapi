import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Assertions, Test } from "java:org.junit.jupiter.api";
import { OpenApiSpec } from "./OpenApiSpec";

@MicronautTest({ startApplication: false })
export class PropertiesConfigurationTest {

    @Test
    placeholdersAreExpanded(): void {
        const info = OpenApiSpec.load("hello-world-v1.1.yml").getInfo();

        Assertions.assertEquals("Hello World", info.getTitle());
        Assertions.assertEquals("A nice API", info.getDescription());
        Assertions.assertEquals("v1.1", info.getVersion());
        Assertions.assertEquals("Fred", info.getContact().getName());
        Assertions.assertEquals("Apache 2.0", info.getLicense().getName());
    }
}
