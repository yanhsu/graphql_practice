package com.ujfang111.jcconf2025.demo.config;

import com.ujfang111.jcconf2025.demo.config.qdsl.support.QuerydslHttpRequestContextAwareServletFilter;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

@Configuration
public class AppConfig {
  @Bean
  public FilterRegistrationBean<QuerydslHttpRequestContextAwareServletFilter> querydslHttpRequestContextAwareServletFilter(
      @Qualifier("requestMappingHandlerMapping") RequestMappingHandlerMapping mapping) {
    FilterRegistrationBean<QuerydslHttpRequestContextAwareServletFilter> bean =
        new FilterRegistrationBean<>();
    bean.setFilter(new QuerydslHttpRequestContextAwareServletFilter(mapping));
    bean.setAsyncSupported(false);
    bean.setEnabled(true);
    bean.setName("querydslHttpRequestContextAwareServletFilter");
    bean.addUrlPatterns("*");
    bean.setOrder(Ordered.LOWEST_PRECEDENCE);
    return bean;
  }
}
