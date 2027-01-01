package io.micronaut.configuration.openapi.docs.dynamicrefs

// tag::clazz[]
case class Page[T](items: List[T], total: Int)
// end::clazz[]
