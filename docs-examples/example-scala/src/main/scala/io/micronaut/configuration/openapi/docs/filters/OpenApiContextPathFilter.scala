package io.micronaut.configuration.openapi.docs.filters

// tag::imports[]
import io.micronaut.context.annotation.{Requires, Value}
import io.micronaut.core.async.publisher.Publishers
import io.micronaut.http.{HttpMethod, HttpRequest, MutableHttpResponse}
import io.micronaut.http.annotation.Filter
import io.micronaut.http.cookie.Cookie
import io.micronaut.http.filter.{HttpServerFilter, ServerFilterChain}
import org.reactivestreams.Publisher

import java.time.Duration
// end::imports[]

// tag::clazz[]
@Filter(
  methods = Array(HttpMethod.GET, HttpMethod.HEAD),
  patterns = Array("/**/rapidoc*", "/**/redoc*", "/**/swagger-ui*", "/**/openapi-explorer*")
)
@Requires(property = "micronaut.server.context-path-header")
class OpenApiContextPathFilter(
  @Value("${micronaut.server.context-path-header}") contextPathHeader: String
) extends HttpServerFilter:

  override def doFilter(
    request: HttpRequest[?],
    chain: ServerFilterChain
  ): Publisher[MutableHttpResponse[?]] =
    Option(request.getHeaders.get(contextPathHeader)) match
      case Some(contextPath) =>
        val contextPathCookie = Cookie.of("contextPath", contextPath).maxAge(Duration.ofMinutes(2))
        Publishers.map(chain.proceed(request), _.cookie(contextPathCookie))
      case None => chain.proceed(request)
// end::clazz[]
