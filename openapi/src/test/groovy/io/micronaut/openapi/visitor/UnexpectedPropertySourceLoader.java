package io.micronaut.openapi.visitor;

import io.micronaut.context.env.ActiveEnvironment;
import io.micronaut.context.env.PropertySource;
import io.micronaut.context.env.PropertySourceLoader;
import io.micronaut.context.env.yaml.YamlPropertySourceLoader;
import io.micronaut.core.io.ResourceLoader;

import java.io.InputStream;
import java.util.Map;
import java.util.Optional;

/**
 * A test loader registered on the annotation processor path, like the OCI configuration loader.
 */
public final class UnexpectedPropertySourceLoader implements PropertySourceLoader {
    @Override
    public Optional<PropertySource> load(String resourceName, ResourceLoader resourceLoader) {
        throw new AssertionError("OpenAPI should not invoke discovered property source loaders");
    }

    @Override
    public Optional<PropertySource> loadEnv(String resourceName, ResourceLoader resourceLoader, ActiveEnvironment environment) {
        throw new AssertionError("OpenAPI should not invoke discovered property source loaders");
    }

    @Override
    public Map<String, Object> read(String name, InputStream input) {
        throw new AssertionError("OpenAPI should not invoke discovered property source loaders");
    }

    public static final class YamlSubclass extends YamlPropertySourceLoader {
        @Override
        protected void processInput(String name, InputStream input, Map<String, Object> map) {
            throw new AssertionError("OpenAPI should not invoke discovered YAML loader subclasses");
        }
    }
}
