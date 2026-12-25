// tag::imports[]
import { Schema } from "java:io.swagger.v3.oas.annotations.media";
import { Documented, ElementType, Retention, RetentionPolicy, Target } from "java:java.lang.annotation";
import { annotation } from "micronaut";
// end::imports[]

// tag::clazz[]
export const MyAnn = annotation(
    Documented,
    Retention(RetentionPolicy.RUNTIME),
    Target([ElementType.PARAMETER, ElementType.FIELD]),
    Schema({ name: "MyPet", description: "Pet description" })
);
// end::clazz[]
