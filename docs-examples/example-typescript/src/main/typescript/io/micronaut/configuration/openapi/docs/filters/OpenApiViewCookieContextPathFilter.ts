// tag::imports[]
import { Requires, Value } from "java:io.micronaut.context.annotation";
import { HttpMethod } from "java:io.micronaut.http";
import type { HttpRequest, MutableHttpResponse } from "java:io.micronaut.http";
import { Filter } from "java:io.micronaut.http.annotation";
import { Cookie } from "java:io.micronaut.http.cookie";
import { HttpServerFilter } from "java:io.micronaut.http.filter";
import type { ServerFilterChain } from "java:io.micronaut.http.filter";
import { Duration } from "java:java.time";
// end::imports[]

// tag::clazz[]
@Requires({ property: "micronaut.server.context-path" })
@Filter({
    methods: [HttpMethod.GET, HttpMethod.HEAD],
    patterns: ["/**/rapidoc*", "/**/redoc*", "/**/swagger-ui*", "/**/openapi-explorer*"]
})
export class OpenApiViewCookieContextPathFilter implements HttpServerFilter.Required {
    private readonly contextPathCookie: Cookie;

    constructor(@Value("${micronaut.server.context-path}") contextPath: string) {
        this.contextPathCookie = Cookie.of("contextPath", contextPath).maxAge(Duration.ofMinutes(2));
    }

    async *doFilter(request: HttpRequest<any>, chain: ServerFilterChain): AsyncGenerator<MutableHttpResponse<any>> {
        for await (const response of chain.proceed(request)) {
            yield response.cookie(this.contextPathCookie);
        }
    }
}
// end::clazz[]
