package io.micronaut.configuration.openapi.docs.customserializers

// tag::clazz[]
// if you want to use generic from fields with type JAXBElement[T]
case class MyJaxbElement[T](`type`: String, value: T)
// end::clazz[]
