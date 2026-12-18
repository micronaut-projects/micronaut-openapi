package io.micronaut.openapi.view

import io.micronaut.openapi.visitor.Pair
import io.micronaut.openapi.visitor.group.OpenApiInfo
import io.swagger.v3.oas.models.OpenAPI
import spock.lang.Specification

class OpenApiOperationViewParseSpec extends Specification {

    void "test set mapping.path with groups"() {
        given:
        var groupOpenApiInfo = new OpenApiInfo(new OpenAPI());
        groupOpenApiInfo.groupName = "Group1"
        groupOpenApiInfo.filename = "swagger-group1.yml"
        String spec = "swagger-ui.enabled=true,mapping.path=/some/papping/path"
        OpenApiViewConfig cfg = OpenApiViewConfig.fromSpecification(spec, Map.of(
                Pair.of("group1", null), groupOpenApiInfo
        ), new Properties(), null)

        expect:
        cfg.mappingPath == "/some/papping/path"
        cfg.swaggerUIConfig.urls
        cfg.swaggerUIConfig.urls.size() == 1
        cfg.swaggerUIConfig.urls[0].url() == "/some/papping/path/swagger-group1.yml"
        cfg.swaggerUIConfig.urls[0].name() == "Group1"
    }

    void "test parse empty OpenApiView specification"() {
        given:
        String spec = ""
        OpenApiViewConfig cfg = OpenApiViewConfig.fromSpecification(spec, null, new Properties(), null)

        expect:
        cfg.enabled == false
    }

    void "test parse OpenApiView specification, views enabled"() {
        given:
        String spec = "mapping.path=somewhere,redoc.enabled=true,rapidoc.enabled=true,swagger-ui.enabled=true,openapi-explorer.enabled=true,scalar.enabled=true"
        OpenApiViewConfig cfg = OpenApiViewConfig.fromSpecification(spec, null, new Properties(), null)

        expect:
        cfg.enabled == true
        cfg.mappingPath == "somewhere"
        cfg.rapidocConfig != null
        cfg.redocConfig != null
        cfg.swaggerUIConfig != null
        cfg.openApiExplorerConfig != null
        cfg.scalarConfig != null
    }

    void "test set empty string in mapping.path"() {
        given:
        String spec = "redoc.enabled=true,rapidoc.enabled=true,swagger-ui.enabled=true,openapi-explorer.enabled=true,scalar.enabled=true,mapping.path="
        OpenApiViewConfig cfg = OpenApiViewConfig.fromSpecification(spec, null, new Properties(), null)

        expect:
        cfg.enabled == true
        cfg.mappingPath == ""
        cfg.rapidocConfig != null
        cfg.redocConfig != null
        cfg.swaggerUIConfig != null
        cfg.openApiExplorerConfig != null
        cfg.scalarConfig != null
    }

    void "test parse OpenApiView specification, redoc enabled"() {
        given:
        String spec = "redoc.enabled=true,redoc.js.url=version123,redoc.spec.url=/my/spec/file.yml"
        OpenApiViewConfig cfg = OpenApiViewConfig.fromSpecification(spec, null, new Properties(), null)

        expect:
        cfg.enabled == true
        cfg.mappingPath == "swagger"
        cfg.rapidocConfig == null
        cfg.swaggerUIConfig == null
        cfg.openApiExplorerConfig == null
        cfg.scalarConfig == null
        cfg.redocConfig != null
        cfg.redocConfig.jsUrl == "version123"
        cfg.redocConfig.specUrl == "/my/spec/file.yml"
    }

    void "test parse OpenApiView specification, rapidoc enabled"() {
        given:
        String spec = "rapidoc.enabled=true,rapidoc.js.url=version123,rapidoc.layout=row,rapidoc.theme=light,rapidoc.spec.url=/my/spec/file.yml"
        OpenApiViewConfig cfg = OpenApiViewConfig.fromSpecification(spec, null, new Properties(), null)

        expect:
        cfg.enabled == true
        cfg.mappingPath == "swagger"
        cfg.redocConfig == null
        cfg.swaggerUIConfig == null
        cfg.openApiExplorerConfig == null
        cfg.scalarConfig == null
        cfg.rapidocConfig != null
        cfg.rapidocConfig.jsUrl == "version123"
        cfg.rapidocConfig.specUrl == "/my/spec/file.yml"
        cfg.rapidocConfig.options['color-scheme'] == RapidocConfig.ColorScheme.LIGHT
        !cfg.rapidocConfig.options.containsKey('theme')
        cfg.rapidocConfig.options['layout'] == RapidocConfig.Layout.ROW
    }

    void "test parse OpenApiView specification, rapidoc color-scheme, theme, scale and radius"() {
        given:
        String spec = "rapidoc.enabled=true,rapidoc.color-scheme=system,rapidoc.theme=cobalt,rapidoc.scale=lg,rapidoc.radius=none"
        OpenApiViewConfig cfg = OpenApiViewConfig.fromSpecification(spec, null, new Properties(), null)

        expect:
        cfg.rapidocConfig.options['color-scheme'] == RapidocConfig.ColorScheme.SYSTEM
        cfg.rapidocConfig.options['theme'] == "cobalt"
        cfg.rapidocConfig.options['scale'] == RapidocConfig.Scale.LG
        cfg.rapidocConfig.options['radius'] == RapidocConfig.Radius.NONE
    }

    void "test parse OpenApiView specification, rapidoc defaults to the dark color-scheme"() {
        given:
        String spec = "rapidoc.enabled=true"
        OpenApiViewConfig cfg = OpenApiViewConfig.fromSpecification(spec, null, new Properties(), null)

        expect:
        cfg.rapidocConfig.options['color-scheme'] == RapidocConfig.ColorScheme.DARK
        !cfg.rapidocConfig.options.containsKey('theme')
    }

    void "test parse OpenApiView specification, rapidoc current option names win over old ones"() {
        given:
        String spec = "rapidoc.enabled=true,rapidoc.theme=light,rapidoc.color-scheme=dark,rapidoc.font-size=largest,rapidoc.scale=sm"
        OpenApiViewConfig cfg = OpenApiViewConfig.fromSpecification(spec, null, new Properties(), null)

        expect:
        cfg.rapidocConfig.options['color-scheme'] == RapidocConfig.ColorScheme.DARK
        cfg.rapidocConfig.options['scale'] == RapidocConfig.Scale.SM
        !cfg.rapidocConfig.options.containsKey('theme')
        !cfg.rapidocConfig.options.containsKey('font-size')
    }

    void "test parse OpenApiView specification, rapidoc font-size maps to scale"() {
        expect:
        RapidocConfig.withCurrentNames(["rapidoc.font-size": fontSize])["rapidoc.scale"] == scale

        where:
        fontSize  | scale
        "default" | "default"
        "large"   | "lg"
        "LARGEST" | "lg"
    }

    void "test parse OpenApiView specification, rapidoc font-size rejects unknown values"() {
        when:
        RapidocConfig.withCurrentNames(["rapidoc.font-size": "larg"])

        then:
        thrown(IllegalArgumentException)
    }

    void "test parse OpenApiView specification, rapidoc font-size is ignored when scale is set"() {
        expect: "an unknown font-size does not fail when scale makes it irrelevant"
        RapidocConfig.withCurrentNames(["rapidoc.scale": "sm", "rapidoc.font-size": "larg"]) == ["rapidoc.scale": "sm"]
    }

    void "test parse OpenApiView specification, rapidoc theme other than light or dark is the palette"() {
        expect:
        RapidocConfig.withCurrentNames(["rapidoc.theme": "jade"]) == ["rapidoc.theme": "jade"]
    }

    void "test parse OpenApiView specification, rapidoc options from before RapiDoc 15"() {
        given:
        String spec = "rapidoc.enabled=true,rapidoc.theme=dark,rapidoc.font-size=largest,rapidoc.bg-color=#fff,rapidoc.nav-item-spacing=compact"
        OpenApiViewConfig cfg = OpenApiViewConfig.fromSpecification(spec, null, new Properties(), null)

        expect:
        cfg.rapidocConfig.options['color-scheme'] == RapidocConfig.ColorScheme.DARK
        cfg.rapidocConfig.options['scale'] == RapidocConfig.Scale.LG
        !cfg.rapidocConfig.options.containsKey('theme')
        !cfg.rapidocConfig.options.containsKey('font-size')
        !cfg.rapidocConfig.options.containsKey('bg-color')
        !cfg.rapidocConfig.options.containsKey('nav-item-spacing')
    }

    void "test parse OpenApiView specification, swagger-ui enabled"() {
        given:
        String spec = "swagger-ui.enabled=true,swagger-ui.js.url=version123,swagger-ui.spec.url=/my/spec/file.yml,swagger-ui.theme=flattop,swagger-ui.deepLinking=false,swagger-ui.persistAuthorization=true"
        OpenApiViewConfig cfg = OpenApiViewConfig.fromSpecification(spec, null, new Properties(), null)

        expect:
        cfg.enabled == true
        cfg.mappingPath == "swagger"
        cfg.redocConfig == null
        cfg.rapidocConfig == null
        cfg.openApiExplorerConfig == null
        cfg.scalarConfig == null
        cfg.swaggerUIConfig != null
        cfg.swaggerUIConfig.jsUrl == "version123"
        cfg.swaggerUIConfig.specUrl == "/my/spec/file.yml"
        cfg.swaggerUIConfig.theme == SwaggerUIConfig.Theme.FLATTOP
        cfg.swaggerUIConfig.options['deepLinking'] == false
        cfg.swaggerUIConfig.options['persistAuthorization'] == true
    }

    void "test parse OpenApiView specification, OpenAPI Explorer enabled"() {
        given:
        String spec = "openapi-explorer.enabled=true,openapi-explorer.js.url=version123,openapi-explorer.spec.url=/my/spec/file.yml"
        OpenApiViewConfig cfg = OpenApiViewConfig.fromSpecification(spec, null, new Properties(), null)

        expect:
        cfg.enabled == true
        cfg.mappingPath == "swagger"
        cfg.rapidocConfig == null
        cfg.swaggerUIConfig == null
        cfg.redocConfig == null
        cfg.scalarConfig == null
        cfg.openApiExplorerConfig != null
        cfg.openApiExplorerConfig.jsUrl == "version123"
        cfg.openApiExplorerConfig.specUrl == "/my/spec/file.yml"
    }

    void "test parse OpenApiView specification, Scalar enabled"() {
        given:
        String spec = "scalar.enabled=true,scalar.js.url=version123,scalar.spec.url=/my/spec/file.yml"
        OpenApiViewConfig cfg = OpenApiViewConfig.fromSpecification(spec, null, new Properties(), null)

        expect:
        cfg.enabled == true
        cfg.mappingPath == "swagger"
        cfg.rapidocConfig == null
        cfg.swaggerUIConfig == null
        cfg.redocConfig == null
        cfg.openApiExplorerConfig == null
        cfg.scalarConfig != null
        cfg.scalarConfig.jsUrl == "version123"
        cfg.scalarConfig.specUrl == "/my/spec/file.yml"
    }
}
