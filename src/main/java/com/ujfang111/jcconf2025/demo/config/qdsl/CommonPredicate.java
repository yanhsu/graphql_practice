package com.ujfang111.jcconf2025.demo.config.qdsl;

import com.querydsl.core.types.dsl.EntityPathBase;
import org.springframework.data.querydsl.binding.QuerydslBinderCustomizer;
import org.springframework.data.querydsl.binding.QuerydslBindings;

import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;

public class CommonPredicate<T extends EntityPathBase<?>> implements QuerydslBinderCustomizer<T> {

  @Override
  public void customize(QuerydslBindings bindings, T root) {

    Class<?>[] classes =
        {String.class, BigDecimal.class, Long.class, LocalDate.class, LocalDateTime.class};

    Arrays.stream(classes)
        .forEach(clazz -> bindings.bind(clazz).all(ExpressionProviderFactory::getPredicate));

    Arrays.stream(root.getType().getDeclaredFields()).map(Field::getType).filter(Class::isEnum)
        .forEach(clazz -> bindings.bind(clazz).all(ExpressionProviderFactory::getPredicate));
  }
}
