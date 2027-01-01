package io.micronaut.configuration.openapi.docs.dynamicrefs

// tag::clazz[]
class LocalizedCategory(
  children: List[BaseCategory],
  val displayName: String,
  val locale: String
) extends BaseCategory(children)
// end::clazz[]
