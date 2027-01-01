package io.micronaut.configuration.openapi.docs.schemas

// tag::imports[]
import io.swagger.v3.oas.annotations.media.Schema

import java.lang.annotation.{Documented, ElementType, Retention, RetentionPolicy, Target}
import scala.annotation.StaticAnnotation
// end::imports[]

// tag::clazz[]
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(Array(ElementType.PARAMETER, ElementType.FIELD))
@Schema(name = "MyPet", description = "Pet description")
class MyAnn extends StaticAnnotation
// end::clazz[]
