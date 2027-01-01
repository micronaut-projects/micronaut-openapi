import { Introspected } from "java:io.micronaut.core.annotation";
import type { JAXBElement } from "java:jakarta.xml.bind";
import type { XmlElement } from "./XmlElement";
import type { XmlElement2 } from "./XmlElement2";
import type { XmlElement3 } from "./XmlElement3";

// tag::clazz[]
@Introspected
export class MyDto {
    xmlElement!: JAXBElement<XmlElement>;
    xmlElement2!: JAXBElement<XmlElement2>;
    xmlElement3!: JAXBElement<XmlElement3>;
}
// end::clazz[]
