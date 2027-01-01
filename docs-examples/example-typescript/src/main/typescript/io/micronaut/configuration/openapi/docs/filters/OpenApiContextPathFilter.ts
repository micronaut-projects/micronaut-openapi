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
@Filter({
    methods: [HttpMethod.GET, HttpMethod.HEAD],
    patterns: ["/**/rapidoc*", "/**/redoc*", "/**/swagger-ui*", "/**/openapi-explorer*"]
})
@Requires({ property: "micronaut.server.context-path-header" })
export class OpenApiContextPathFilter implements HttpServerFilter.Required {

    constructor(@Value("${micronaut.server.context-path-header}") private readonly contextPathHeader: string) {
    }

    async *doFilter(request: HttpRequest<any>, chain: ServerFilterChain): AsyncGenerator<MutableHttpResponse<any>> {
        const contextPath = request.getHeaders().get(this.contextPathHeader);
        for await (const response of chain.proceed(request)) {
            if (contextPath !== null) {
                response.cookie(Cookie.of("contextPath", contextPath).maxAge(Duration.ofMinutes(2)));
            }
            yield response;
        }
    }
}
// end::clazz[]
