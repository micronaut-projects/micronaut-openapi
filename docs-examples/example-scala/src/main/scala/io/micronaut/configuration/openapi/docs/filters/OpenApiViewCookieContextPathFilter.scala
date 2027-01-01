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
@Requires(property = "micronaut.server.context-path")
@Filter(
  methods = Array(HttpMethod.GET, HttpMethod.HEAD),
  patterns = Array("/**/rapidoc*", "/**/redoc*", "/**/swagger-ui*", "/**/openapi-explorer*")
)
class OpenApiViewCookieContextPathFilter(
  @Value("${micronaut.server.context-path}") contextPath: String
) extends HttpServerFilter:

  private val contextPathCookie = Cookie.of("contextPath", contextPath).maxAge(Duration.ofMinutes(2))

  override def doFilter(
    request: HttpRequest[?],
    chain: ServerFilterChain
  ): Publisher[MutableHttpResponse[?]] =
    Publishers.map(chain.proceed(request), _.cookie(contextPathCookie))
// end::clazz[]
