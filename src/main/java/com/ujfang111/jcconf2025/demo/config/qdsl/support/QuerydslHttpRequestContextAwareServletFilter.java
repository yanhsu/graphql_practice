package com.ujfang111.jcconf2025.demo.config.qdsl.support;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.querydsl.core.types.EntityPath;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import lombok.SneakyThrows;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.querydsl.EntityPathResolver;
import org.springframework.data.querydsl.SimpleEntityPathResolver;
import org.springframework.data.querydsl.binding.QuerydslPredicate;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerExecutionChain;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

import java.io.IOException;
import java.lang.reflect.Parameter;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.concurrent.ExecutionException;

public class QuerydslHttpRequestContextAwareServletFilter implements Filter {

  private static final Logger logger = LoggerFactory.getLogger(QuerydslHttpRequestContextAwareServletFilter.class);

  private static final EntityPathResolver entityPathResolver = SimpleEntityPathResolver.INSTANCE;

  private final RequestMappingHandlerMapping mapping;

  Map<String, Class<?>> URI_SEARCH_RESOURCE_TYPE_MAPPINGS = new TreeMap<>((s1, s2) -> {
    if (s1.length() > s2.length()) {
      return -1;
    } else if (s1.length() < s2.length()) {
      return 1;
    } else {
      /*
       * Equal length's so lexicographically comparison
       */
      return s1.compareTo(s2);
    }
  });

  static LoadingCache<Class<?>, EntityPath<?>> loadingCache = CacheBuilder.newBuilder()
    .build(new CacheLoader<>() {
      @Override
      public EntityPath<?> load(Class<?> domainClass) throws Exception {
        return entityPathResolver.createPath(domainClass);
      }
    });

  /**
   * Constructor
   *
   * @param mapping - A mapping of URI to corresponding search resource class.
   */
  public QuerydslHttpRequestContextAwareServletFilter(RequestMappingHandlerMapping mapping) {

    this.mapping = mapping;

    try {
      loadingCache.getAll(this.URI_SEARCH_RESOURCE_TYPE_MAPPINGS.values());
    } catch (ExecutionException ex) {
      throw new RuntimeException("Failed to instantiate filter, possible mis-configurations?", ex);
    }
  }

  @Override
  public void init(FilterConfig filterConfig) {

  }

  @Override
  public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
    throws IOException, ServletException {

    try {
      HttpServletRequest req = (HttpServletRequest) request;
      final String request_uri = req.getRequestURI();

      if (URI_SEARCH_RESOURCE_TYPE_MAPPINGS.keySet()
        .stream()
        .noneMatch(request_uri::equals))
        preHandle(req);


      Optional<EntityPath<?>> optionalPath = URI_SEARCH_RESOURCE_TYPE_MAPPINGS.keySet()
        .stream()
        .filter(k -> k.equalsIgnoreCase(request_uri))
        .findFirst()
        .map(k -> URI_SEARCH_RESOURCE_TYPE_MAPPINGS.get(k))
        .map(k -> {
          try {
            return loadingCache.get(k);
          } catch (Exception ex) {
            throw new RuntimeException("Failed to load Path for " + "request uri: " + request_uri);
          }
        });

      if (optionalPath.isPresent()) {
        logger.debug("Processing {} on URI: {} for EntityPath: {}",
          QuerydslHttpRequestContext.class, request_uri, optionalPath.get()
            .getClass()
            .getCanonicalName());
        QuerydslHttpRequestContext context = new QuerydslHttpRequestContext(optionalPath.get(), req);
        QuerydslHttpRequestContextHolder.setContext(context);
        chain.doFilter(context.getWrappedHttpServletRequest(), response);
      } else {
        chain.doFilter(req, response);
      }
    } finally {
      QuerydslHttpRequestContextHolder.clearContext();
    }
  }

  @Override
  public void destroy() {

  }

  @SneakyThrows
  public void preHandle(HttpServletRequest request) {
    HandlerExecutionChain chain = mapping.getHandler(request);
    if (chain == null) {
      URI_SEARCH_RESOURCE_TYPE_MAPPINGS.put(request.getRequestURI(), null);
      return;
    }

    for (Parameter parameter : ((HandlerMethod) chain.getHandler()).getMethod().getParameters()) {
      if (parameter.isAnnotationPresent(QuerydslPredicate.class)) {
        QuerydslPredicate querydslPredicate = parameter.getAnnotation(QuerydslPredicate.class);
        URI_SEARCH_RESOURCE_TYPE_MAPPINGS.put(request.getRequestURI(), querydslPredicate.root());
        return;
      }
    }
    URI_SEARCH_RESOURCE_TYPE_MAPPINGS.put(request.getRequestURI(), null);
  }
}
