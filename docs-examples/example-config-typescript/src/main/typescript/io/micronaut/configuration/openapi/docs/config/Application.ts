// tag::imports[]
import { Micronaut } from "java:io.micronaut.runtime";
import { OpenAPIDefinition } from "java:io.swagger.v3.oas.annotations";
import { Contact, Info, License } from "java:io.swagger.v3.oas.annotations.info";
// end::imports[]

// tag::clazz[]
@OpenAPIDefinition({
    info: Info({
        title: "${my.api.title}",
        version: "${api.version}",
        description: "${openapi.description}",
        license: License({ name: "Apache 2.0", url: "https://foo.bar" }),
        contact: Contact({ url: "https://gigantic-server.com", name: "Fred", email: "Fred@gigagantic-server.com" })
    })
})
export class Application {

    static main(args: string[]): void {
        Micronaut.run(Application, ...args);
    }
}
// end::clazz[]
