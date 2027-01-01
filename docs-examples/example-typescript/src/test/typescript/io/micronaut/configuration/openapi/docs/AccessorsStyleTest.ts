import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { List } from "java:java.util";
import { Assertions, Test } from "java:org.junit.jupiter.api";
import { OpenApiSpec } from "./OpenApiSpec";

@MicronautTest({ startApplication: false })
export class AccessorsStyleTest {

    @Test
    customAccessorsAreDetected(): void {
        const person = OpenApiSpec.load().getComponents().getSchemas().get("Person")!;

        Assertions.assertEquals(List.of("name", "debtValue", "totalGoals"), List.copyOf(person.getProperties().keySet()));
        Assertions.assertEquals("string", person.getProperties().get("name")!.getType());
        Assertions.assertEquals("integer", person.getProperties().get("debtValue")!.getType());
        Assertions.assertEquals("integer", person.getProperties().get("totalGoals")!.getType());
    }
}
