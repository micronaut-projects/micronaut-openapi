package io.micronaut.openapi.visitor

import io.micronaut.openapi.AbstractOpenApiTypeElementSpec
import io.swagger.v3.oas.models.OpenAPI

class OpenApiSchemaPropertyDescriptionSpec extends AbstractOpenApiTypeElementSpec {

    void "test property description doesn't replace the description of the referenced schema"() {
        when:
        buildBeanDefinition('test.MyBean', '''
package test;

import com.fasterxml.jackson.annotation.JsonClassDescription;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.swagger.v3.oas.annotations.media.Schema;

@Controller
class MyController {

    @Get
    public Capabilities capabilities() {
        return null;
    }
}

class Capabilities {

    private Period fieldAnnotated;
    private Window getterAnnotated;
    private Range setterAnnotated;
    private Page first;
    private Page second;
    private Sort jacksonDescribed;
    private Direction enumeration;
    private Filter undocumented;
    private Cursor schemaDescribed;

    @Schema(description = "field property")
    private Token token;

    public Period getFieldAnnotated() { return fieldAnnotated; }
    public void setFieldAnnotated(Period value) { fieldAnnotated = value; }

    @Schema(description = "getter property")
    public Window getGetterAnnotated() { return getterAnnotated; }
    public void setGetterAnnotated(Window value) { getterAnnotated = value; }

    public Range getSetterAnnotated() { return setterAnnotated; }
    @Schema(description = "setter property")
    public void setSetterAnnotated(Range value) { setterAnnotated = value; }

    @Schema(description = "first property")
    public Page getFirst() { return first; }
    public void setFirst(Page value) { first = value; }

    @Schema(description = "second property")
    public Page getSecond() { return second; }
    public void setSecond(Page value) { second = value; }

    @Schema(description = "jackson property")
    public Sort getJacksonDescribed() { return jacksonDescribed; }
    public void setJacksonDescribed(Sort value) { jacksonDescribed = value; }

    @Schema(description = "enum property")
    public Direction getEnumeration() { return enumeration; }
    public void setEnumeration(Direction value) { enumeration = value; }

    @Schema(description = "undocumented property")
    public Filter getUndocumented() { return undocumented; }
    public void setUndocumented(Filter value) { undocumented = value; }

    @Schema(description = "cursor property")
    public Cursor getSchemaDescribed() { return schemaDescribed; }
    public void setSchemaDescribed(Cursor value) { schemaDescribed = value; }

    public Token getToken() { return token; }
    public void setToken(Token value) { token = value; }
}

/** The period. */
class Period {
    public String getValue() { return null; }
}

/** The window. */
class Window {
    public String getValue() { return null; }
}

/** The range. */
class Range {
    public String getValue() { return null; }
}

/** The page. */
class Page {
    public String getValue() { return null; }
}

/** Javadoc of the sort. */
@JsonClassDescription("The sort.")
class Sort {
    public String getValue() { return null; }
}

/** The direction. */
enum Direction {
    ASC,
    DESC
}

class Filter {
    public String getValue() { return null; }
}

/** Javadoc of the cursor. */
@Schema(description = "The cursor.")
class Cursor {
    public String getValue() { return null; }
}

/** The token. */
class Token {
    public String getValue() { return null; }
}

@jakarta.inject.Singleton
class MyBean {}
''')
        OpenAPI openAPI = Utils.testReference
        def schemas = openAPI.components.schemas
        def properties = schemas.Capabilities.properties

        then: "the referenced schemas are described by their classes"
        schemas.Period.description == 'The period.'
        schemas.Window.description == 'The window.'
        schemas.Range.description == 'The range.'
        schemas.Page.description == 'The page.'
        schemas.Sort.description == 'The sort.'
        schemas.Direction.description == 'The direction.'
        schemas.Filter.description == null
        schemas.Cursor.description == 'The cursor.'
        schemas.Token.description == 'The token.'

        and: "the properties keep their own descriptions"
        properties.getterAnnotated.description == 'getter property'
        properties.setterAnnotated.description == 'setter property'
        properties.first.description == 'first property'
        properties.second.description == 'second property'
        properties.jacksonDescribed.description == 'jackson property'
        properties.enumeration.description == 'enum property'
        properties.undocumented.description == 'undocumented property'
        properties.schemaDescribed.description == 'cursor property'
        properties.token.description == 'field property'
    }
}
