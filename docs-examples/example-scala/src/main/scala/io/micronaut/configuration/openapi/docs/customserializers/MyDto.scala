package io.micronaut.configuration.openapi.docs.customserializers

import jakarta.xml.bind.JAXBElement

// tag::clazz[]
case class MyDto(
  xmlElement: JAXBElement[? <: XmlElement],
  xmlElement2: JAXBElement[? <: XmlElement2],
  xmlElement3: JAXBElement[? <: XmlElement3]
)
// end::clazz[]
