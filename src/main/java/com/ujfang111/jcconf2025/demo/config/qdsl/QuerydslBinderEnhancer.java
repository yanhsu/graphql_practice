package com.ujfang111.jcconf2025.demo.config.qdsl;

import com.querydsl.core.types.dsl.EntityPathBase;
import org.springframework.data.querydsl.binding.QuerydslBinderCustomizer;
import org.springframework.data.querydsl.binding.QuerydslBindings;

public interface QuerydslBinderEnhancer<T extends EntityPathBase<?>>
    extends QuerydslBinderCustomizer<T> {

  @Override
  default void customize(QuerydslBindings bindings, T root) {
    new CommonPredicate<T>().customize(bindings, root);
  }
}
