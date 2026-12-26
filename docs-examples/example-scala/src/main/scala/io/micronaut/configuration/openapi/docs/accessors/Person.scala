package io.micronaut.configuration.openapi.docs.accessors

// tag::imports[]
import io.micronaut.core.annotation.Introspected
// end::imports[]

// tag::clazz[]
@Introspected
case class Person(name: String, debtValue: Int, totalGoals: Int)
// end::clazz[]
