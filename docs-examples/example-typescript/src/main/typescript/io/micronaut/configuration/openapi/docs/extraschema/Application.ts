// tag::imports[]
import { OpenAPIExtraSchema } from "java:io.micronaut.openapi.annotation";
import { ExcludedModel } from "./ExcludedModel";
import { UnusedModel1 } from "./UnusedModel1";
// end::imports[]

// tag::clazz[]
@OpenAPIExtraSchema({
    // classes to add
    classes: UnusedModel1,
    // excluded classes, which marked with `@OpenAPIExtraSchema` annotation
    excludeClasses: ExcludedModel,
    // exclude classes by packages
    excludePackages: "io.micronaut.configuration.openapi.docs.extraschema.exclude",
    // include classes by packages
    packages: "io.micronaut.configuration.openapi.docs.extraschema.extra"
})
export class Application {
}
// end::clazz[]
