/*
 * Copyright 2017-2023 original authors
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.micronaut.openapi.view;

import org.jspecify.annotations.Nullable;
import io.micronaut.inject.visitor.VisitorContext;
import io.micronaut.openapi.view.OpenApiViewConfig.RendererType;
import io.micronaut.openapi.visitor.Pair;
import io.micronaut.openapi.visitor.group.OpenApiInfo;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import static io.micronaut.openapi.visitor.StringUtil.SLASH;

/**
 * RapiDoc configuration.
 *
 * @author croudet
 */
public final class RapidocConfig extends AbstractViewConfig {

    public static final String RAPIDOC_PREFIX = "rapidoc.";
    private static final String DEFAULT_RAPIDOC_JS_PATH = OpenApiViewConfig.RESOURCE_DIR + SLASH;

    private static final List<String> RESOURCE_FILES = Collections.singletonList(
        DEFAULT_RAPIDOC_JS_PATH + "rapidoc-min.js"
    );

    private static final Map<String, Object> DEFAULT_OPTIONS = new HashMap<>();

    // https://rapidocui.com/docs/rapidoc/reference/
    private static final Map<String, Function<String, Object>> VALID_OPTIONS = new HashMap<>(47);

    static {
        VALID_OPTIONS.put("style", AbstractViewConfig::asString);

        // General
        VALID_OPTIONS.put("spec-url", AbstractViewConfig::asString);
        VALID_OPTIONS.put("update-route", AbstractViewConfig::asBoolean);
        VALID_OPTIONS.put("sort-tags", AbstractViewConfig::asBoolean);
        VALID_OPTIONS.put("sort-endpoints-by", new EnumConverter<>(EndPoint.class));
        VALID_OPTIONS.put("heading-text", AbstractViewConfig::asString);
        VALID_OPTIONS.put("goto-path", AbstractViewConfig::asString);
        VALID_OPTIONS.put("fill-request-fields-with-example", AbstractViewConfig::asBoolean);
        VALID_OPTIONS.put("persist-auth", AbstractViewConfig::asBoolean);

        // UI Colors and Fonts
        VALID_OPTIONS.put("color-scheme", new EnumConverter<>(ColorScheme.class));
        VALID_OPTIONS.put("theme", AbstractViewConfig::asString);
        VALID_OPTIONS.put("scale", new EnumConverter<>(Scale.class));
        VALID_OPTIONS.put("radius", new EnumConverter<>(Radius.class));
        VALID_OPTIONS.put("primary-color", AbstractViewConfig::asString);
        VALID_OPTIONS.put("css-file", AbstractViewConfig::asString);
        VALID_OPTIONS.put("css-classes", AbstractViewConfig::asString);

        // Navigation bar settings (only applicable in read and focused render style)
        VALID_OPTIONS.put("show-method-in-nav-bar", ShowMethodInNavBar::byCode);
        VALID_OPTIONS.put("use-path-in-nav-bar", AbstractViewConfig::asBoolean);

        // UI Layout & Placement
        VALID_OPTIONS.put("layout", new EnumConverter<>(Layout.class));
        VALID_OPTIONS.put("render-style", new EnumConverter<>(RenderStyle.class));
        VALID_OPTIONS.put("response-area-height", AbstractViewConfig::asString);

        // Hide/Show Sections
        VALID_OPTIONS.put("show-info", AbstractViewConfig::asBoolean);
        VALID_OPTIONS.put("info-description-headings-in-navbar", AbstractViewConfig::asBoolean);
        VALID_OPTIONS.put("show-components", AbstractViewConfig::asBoolean);
        VALID_OPTIONS.put("show-header", AbstractViewConfig::asBoolean);
        VALID_OPTIONS.put("allow-authentication", AbstractViewConfig::asBoolean);
        VALID_OPTIONS.put("allow-spec-url-load", AbstractViewConfig::asBoolean);
        VALID_OPTIONS.put("allow-spec-file-load", AbstractViewConfig::asBoolean);
        VALID_OPTIONS.put("allow-spec-file-download", AbstractViewConfig::asBoolean);
        VALID_OPTIONS.put("allow-search", AbstractViewConfig::asBoolean);
        VALID_OPTIONS.put("allow-advanced-search", AbstractViewConfig::asBoolean);
        VALID_OPTIONS.put("allow-try", AbstractViewConfig::asBoolean);
        VALID_OPTIONS.put("show-curl-before-try", AbstractViewConfig::asBoolean);
        VALID_OPTIONS.put("allow-server-selection", AbstractViewConfig::asBoolean);
        VALID_OPTIONS.put("allow-schema-description-expand-toggle", AbstractViewConfig::asBoolean);

        // Schema Section Settings
        VALID_OPTIONS.put("schema-style", new EnumConverter<>(SchemaStyle.class));
        VALID_OPTIONS.put("schema-expand-level", AbstractViewConfig::asString);
        VALID_OPTIONS.put("schema-description-expanded", AbstractViewConfig::asBoolean);
        VALID_OPTIONS.put("schema-hide-read-only", new EnumConverter<>(SchemaHideReadOnly.class));
        VALID_OPTIONS.put("schema-hide-write-only", new EnumConverter<>(SchemaHideWriteOnly.class));
        VALID_OPTIONS.put("default-schema-tab", new EnumConverter<>(DefaultSchemaTab.class));

        // API Server & calls
        VALID_OPTIONS.put("server-url", AbstractViewConfig::asString);
        VALID_OPTIONS.put("default-api-server", AbstractViewConfig::asString);
        VALID_OPTIONS.put("api-key-name", AbstractViewConfig::asString);
        VALID_OPTIONS.put("api-key-location", new EnumConverter<>(ApiKeyLocation.class));
        VALID_OPTIONS.put("api-key-value", AbstractViewConfig::asString);
        VALID_OPTIONS.put("fetch-credentials", FetchCredentials::byCode);

        DEFAULT_OPTIONS.put("show-header", Boolean.FALSE);
        DEFAULT_OPTIONS.put("color-scheme", ColorScheme.DARK);
        DEFAULT_OPTIONS.put("layout", Layout.ROW);
        DEFAULT_OPTIONS.put("sort-tags", Boolean.TRUE);
        DEFAULT_OPTIONS.put("sort-endpoints-by", EndPoint.METHOD);
    }

    /**
     * Rapidoc fetch-credentials.
     */
    enum FetchCredentials {
        OMIT("omit"),
        SAME_ORIGIN("same-origin"),
        INCLUDE("include"),
        ;

        private static final Map<String, FetchCredentials> BY_CODE = Map.copyOf(Arrays.stream(values())
            .collect(Collectors.toMap(v -> v.code, Function.identity())));

        private final String code;

        FetchCredentials(String code) {
            this.code = code;
        }

        @Override
        public String toString() {
            return code;
        }

        public static FetchCredentials byCode(String code) {
            FetchCredentials value = BY_CODE.get(code.toLowerCase(Locale.ENGLISH));
            if (value == null) {
                throw new IllegalArgumentException("Unknown value " + code);
            }
            return value;
        }
    }

    /**
     * Rapidoc show-method-in-nav-bar.
     */
    enum ShowMethodInNavBar {
        FALSE("false"),
        AS_PLAIN_TEXT("as-plain-text"),
        AS_COLORED_TEXT("as-colored-text"),
        AS_COLORED_BLOCK("as-colored-block"),
        ;

        private static final Map<String, ShowMethodInNavBar> BY_CODE = Map.copyOf(Arrays.stream(values())
            .collect(Collectors.toMap(v -> v.code, Function.identity())));

        private final String code;

        ShowMethodInNavBar(String code) {
            this.code = code;
        }

        @Override
        public String toString() {
            return code;
        }

        public static ShowMethodInNavBar byCode(String code) {
            ShowMethodInNavBar value = BY_CODE.get(code.toLowerCase(Locale.ENGLISH));
            if (value == null) {
                throw new IllegalArgumentException("Unknown value " + code);
            }
            return value;
        }
    }

    /**
     * Rapidoc api key location.
     */
    enum ApiKeyLocation {
        HEADER, QUERY;

        @Override
        public String toString() {
            return name().toLowerCase(Locale.US);
        }
    }

    /**
     * Rapidoc schema-hide-read-only.
     */
    enum SchemaHideReadOnly {
        DEFAULT, NEVER;

        @Override
        public String toString() {
            return name().toLowerCase(Locale.US);
        }
    }

    /**
     * Rapidoc schema-hide-write-only.
     */
    enum SchemaHideWriteOnly {
        DEFAULT, NEVER;

        @Override
        public String toString() {
            return name().toLowerCase(Locale.US);
        }
    }

    /**
     * Rapidoc default schema tab styles.
     */
    enum DefaultSchemaTab {
        SCHEMA, EXAMPLE;

        @Override
        public String toString() {
            return name().toLowerCase(Locale.US);
        }
    }

    /**
     * Rapidoc schema styles.
     */
    enum SchemaStyle {
        TREE, TABLE;

        @Override
        public String toString() {
            return name().toLowerCase(Locale.US);
        }
    }

    /**
     * Rapidoc render styles.
     */
    enum RenderStyle {
        READ, VIEW, FOCUSED;

        @Override
        public String toString() {
            return name().toLowerCase(Locale.US);
        }
    }

    /**
     * Rapidoc end point sorting.
     */
    enum EndPoint {
        PATH, METHOD, SUMMARY, NONE;

        @Override
        public String toString() {
            return name().toLowerCase(Locale.US);
        }
    }

    /**
     * RapiDoc color-scheme: light or dark mode, or the one the reader's system or the page asks for.
     */
    enum ColorScheme {
        LIGHT, DARK, SYSTEM, AUTO;

        @Override
        public String toString() {
            return name().toLowerCase(Locale.US);
        }
    }

    /**
     * RapiDoc scale: the size of text and spacing.
     */
    enum Scale {
        SM, DEFAULT, LG;

        @Override
        public String toString() {
            return name().toLowerCase(Locale.US);
        }
    }

    /**
     * RapiDoc radius: how round corners are.
     */
    enum Radius {
        NONE, SM, MD, LG, FULL;

        @Override
        public String toString() {
            return name().toLowerCase(Locale.US);
        }
    }

    /**
     * Rapidoc layouts.
     */
    enum Layout {
        ROW, COLUMN;

        @Override
        public String toString() {
            return name().toLowerCase(Locale.US);
        }
    }

    RapiPDFConfig rapiPDFConfig;

    private RapidocConfig(Map<Pair<String, String>, OpenApiInfo> openApiInfos) {
        super(RAPIDOC_PREFIX, openApiInfos);
        jsUrl = DEFAULT_RAPIDOC_JS_PATH;
    }

    /**
     * Builds a RapidocConfig given a set of properties.
     *
     * @param properties A set of properties.
     * @param openApiInfos Open API info objects.
     * @param context Visitor context.
     *
     * @return A RapidocConfig.
     */
    static RapidocConfig fromProperties(Map<String, String> properties, Map<Pair<String, String>, OpenApiInfo> openApiInfos, VisitorContext context) {
        return AbstractViewConfig.fromProperties(new RapidocConfig(openApiInfos), DEFAULT_OPTIONS, withCurrentNames(properties), RendererType.RAPIDOC, context);
    }

    /**
     * Before RapiDoc 15, {@code theme} was {@code light} or {@code dark}; that is now {@code color-scheme},
     * and {@code theme} names the accent palette ({@code cobalt}, {@code jade}, ...) or a hex color. RapiDoc 11
     * replaced {@code font-size} with {@code scale}. The old names keep working, but only where the current
     * name is not set: {@code rapidoc.color-scheme} and {@code rapidoc.scale} always win.
     *
     * @param properties The view properties.
     *
     * @return The properties, with the old names replaced by the current ones.
     */
    static Map<String, String> withCurrentNames(Map<String, String> properties) {
        String themeKey = RAPIDOC_PREFIX + "theme";
        String fontSizeKey = RAPIDOC_PREFIX + "font-size";
        String theme = properties.get(themeKey);
        boolean themeIsMode = theme != null && ("light".equalsIgnoreCase(theme.trim()) || "dark".equalsIgnoreCase(theme.trim()));
        if (!themeIsMode && !properties.containsKey(fontSizeKey)) {
            return properties;
        }
        var result = new HashMap<>(properties);
        if (themeIsMode) {
            result.remove(themeKey);
            result.putIfAbsent(RAPIDOC_PREFIX + "color-scheme", theme.trim());
        }
        String fontSize = result.remove(fontSizeKey);
        String scaleKey = RAPIDOC_PREFIX + "scale";
        if (fontSize != null && !result.containsKey(scaleKey)) {
            result.put(scaleKey, scaleForFontSize(fontSize));
        }
        return result;
    }

    private static String scaleForFontSize(String fontSize) {
        return switch (fontSize.trim().toLowerCase(Locale.US)) {
            case "default" -> Scale.DEFAULT.toString();
            case "large", "largest" -> Scale.LG.toString();
            default -> throw new IllegalArgumentException("Unknown value " + fontSize);
        };
    }

    @Override
    public String render(String template, @Nullable VisitorContext context) {
        template = rapiPDFConfig.render(template, RendererType.RAPIDOC, context);
        template = OpenApiViewConfig.replacePlaceHolder(template, "rapidoc.js.url.prefix", isDefaultJsUrl ? getFinalUrlPrefix(RendererType.RAPIDOC, context) : jsUrl);
        return OpenApiViewConfig.replacePlaceHolder(template, "rapidoc.attributes", toHtmlAttributes());
    }

    @Override
    protected Function<String, Object> getConverter(String key) {
        return VALID_OPTIONS.get(key);
    }

    @Override
    protected List<String> getResources() {
        return RESOURCE_FILES;
    }
}
