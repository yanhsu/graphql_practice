package com.ujfang111.jcconf2025.demo.config.qdsl.support.graphql;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.EntityPath;
import com.querydsl.core.types.Predicate;
import com.ujfang111.jcconf2025.demo.config.qdsl.Operator;
import com.ujfang111.jcconf2025.demo.config.qdsl.support.QuerydslHttpRequestContext;
import com.ujfang111.jcconf2025.demo.config.qdsl.support.QuerydslHttpRequestContextHolder;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.core.convert.ConversionService;
import org.springframework.data.querydsl.EntityPathResolver;
import org.springframework.data.querydsl.SimpleEntityPathResolver;
import org.springframework.data.querydsl.binding.QuerydslBindingsFactory;
import org.springframework.data.querydsl.binding.QuerydslPredicateBuilder;
import org.springframework.data.util.TypeInformation;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import java.util.List;

@Service
public class GraphqlFilterBridge {

  private static final EntityPathResolver entityPathResolver = SimpleEntityPathResolver.INSTANCE;

  protected final QuerydslPredicateBuilder predicateBuilder;

  private final QuerydslBindingsFactory bindingsFactory;

  public GraphqlFilterBridge(ConversionService defaultConversionService,
      QuerydslBindingsFactory bindingsFactory) {
    this.predicateBuilder =
        new QuerydslPredicateBuilder(defaultConversionService, SimpleEntityPathResolver.INSTANCE);
    this.bindingsFactory = bindingsFactory;
  }

  public Predicate toPredicate(List<Criterion> criteria, Class<?> clazz) {
    TypeInformation<?> typeInformation = TypeInformation.of(clazz);
    EntityPath<?> root = entityPathResolver.createPath(clazz);
    QuerydslHttpRequestContext context = new QuerydslHttpRequestContext(root, toValues(criteria));
    QuerydslHttpRequestContextHolder.setContext(context);

    MultiValueMap<String, Object> transFormedValueMap = new LinkedMultiValueMap<>();

    context.getTransformed_parameters()
        .forEach((k, v) -> v.forEach(vv -> transFormedValueMap.add(k, vv)));

    Predicate predicate = predicateBuilder.getPredicate(typeInformation, transFormedValueMap,
        this.bindingsFactory.createBindingsFor(typeInformation));

    return new BooleanBuilder(predicate);
  }

  private MultiValueMap<String, Object> toValues(List<Criterion> criteria) {
    MultiValueMap<String, Object> valueMap = new LinkedMultiValueMap<>();
    if (CollectionUtils.isEmpty(criteria))
      return valueMap;
    criteria.forEach(criterion -> valueMap.add(criterion.field(),
        processOperations(criterion.value(), criterion.operations(), 0)));
    return valueMap;
  }

  private static String processOperations(String value, List<Operator> operations, int index) {
    if (index > operations.size() - 1) {
      return value;
    }
    return operations.get(index) + "(" + processOperations(value, operations, index + 1) + ")";
  }

}
