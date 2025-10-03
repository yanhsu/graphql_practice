package com.ujfang111.jcconf2025.demo.config.qdsl.support.graphql;

import org.apache.commons.collections4.CollectionUtils;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Stream;

public record Filter(List<Criterion> criteria,
                     int size, int page,
                     List<String> orders,
                     boolean individualMode) {

  private static Stream<Criterion> it;

  public Pageable toPageable() {
    return PageRequest.of(page, size, toSort());
  }

  public Sort toSort() {
    Sort sort = Sort.unsorted();

    if (CollectionUtils.isEmpty(orders)) {
      return sort;
    }

    for (String field : orders) {
      if (field.contains(",")) {
        String[] fieldParts = field.split(",");
        String fieldName = fieldParts[0];
        String direction = fieldParts[1];
        Sort newSort = Sort.by(Sort.Direction.fromString(direction), fieldName);
        sort = sort.and(newSort);
      } else {
        sort = sort.and(Sort.by(field));
      }
    }
    return sort;
  }

  public List<Criterion> toRootCriteria() {
    return Optional.ofNullable(criteria).map(Collection::stream)
      .map(it -> it.filter( criterion-> Objects.nonNull(criterion.field()))
              .filter(Predicate.not(criterion -> criterion.field().contains("."))).toList()).orElse(Collections.emptyList());
  }

  public List<Criterion> toNodeCriteria(String node) {
    return Optional.ofNullable(criteria).map(Collection::stream)
            .map(it -> it.filter( criterion-> Objects.nonNull(criterion.field()))
            .filter(criterion -> criterion.field().contains(node + "."))
      .map(criterion -> new Criterion(criterion.field().substring(node.length() + 1), criterion.value(), criterion.operations()))
      .toList()).orElse(Collections.emptyList());
  }
}
