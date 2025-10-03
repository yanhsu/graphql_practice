package com.ujfang111.jcconf2025.demo.config.qdsl.support;


import com.querydsl.core.types.EntityPath;
import com.querydsl.core.types.Path;
import com.ujfang111.jcconf2025.demo.config.qdsl.ExpressionProvider;
import com.ujfang111.jcconf2025.demo.config.qdsl.ExpressionProviderFactory;
import com.ujfang111.jcconf2025.demo.config.qdsl.Operator;
import com.ujfang111.jcconf2025.demo.config.qdsl.OperatorAndValue;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;
import lombok.Getter;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Validate;
import org.springframework.util.MultiValueMap;

import java.lang.reflect.Array;
import java.util.*;
import java.util.stream.Collectors;

@SuppressWarnings({"rawtypes"})
public final class QuerydslHttpRequestContext {

  private final EntityPath<?> root;
  private final HttpServletRequest servletRequest;
  private final Map<String, Collection<String>> original_parameters = new LinkedHashMap<>();
  @Getter
  private final Map<String, Collection<String>> transformed_parameters;

  /**
   * Constructor
   *
   * <p>
   * This constructor extracts the original request parameters and also
   * creates a local transformed parameter list devoid of any value operators
   * this component supports.
   * </p>
   *
   * @param root           Root {@link EntityPath} for this context
   * @param servletRequest {@link HttpServletRequest}
   */
  public QuerydslHttpRequestContext(EntityPath<?> root, HttpServletRequest servletRequest) {
    Validate.notNull(root, "EntityPath must not be null");
    Validate.notNull(servletRequest, "HttpServletRequest must not be null");
    this.root = root;
    this.servletRequest = servletRequest;

    this.servletRequest.getParameterMap()
      .keySet()
      .forEach(k -> original_parameters.put(String.valueOf(k),
        Arrays.asList(this.servletRequest.getParameterValues(String.valueOf(k)))));

    transformed_parameters = this.original_parameters.keySet()
      .stream()
      .collect(Collectors.toMap(key -> key, key -> original_parameters.get(key)
        .stream()
        .map(this::extractTrueValue)
        .toList(), (e1, e2) -> e1, LinkedHashMap::new));
  }

  /**
   * Constructor
   *
   * <p>
   * This constructor is a bridge for Graphql request until Spring support
   *
   * @Predicate </p>
   */
  public QuerydslHttpRequestContext(EntityPath<?> root, MultiValueMap<String, Object> valueMap) {
    Validate.notNull(root, "EntityPath must not be null");
    this.root = root;
    this.servletRequest = null;

    valueMap.forEach((key, value) -> original_parameters.put(key, value.stream().map(Object::toString).toList()));

    transformed_parameters = this.original_parameters.keySet()
      .stream()
      .collect(Collectors.toMap(key -> key, key -> original_parameters.get(key)
        .stream()
        .map(this::extractTrueValue).toList(), (e1, e2) -> e1, LinkedHashMap::new));
  }


  /**
   * @return decorated {@link HttpServletRequest} object containing search
   * request parameters devoid of any value operators.
   */
  HttpServletRequest getWrappedHttpServletRequest() {
    if (this.transformed_parameters == null || this.transformed_parameters.size() <= 0) {
      return getOriginalHttpServletRequest();
    }
    return new HttpServletRequestWrapper(this.servletRequest) {
      @Override
      public String getParameter(String name) {
        Collection<String> values = getParameterValuesAsList(name);
        if (CollectionUtils.isNotEmpty(values)) {
          return values.iterator()
            .next();
        }
        return super.getParameter(name);
      }

      @Override
      public Map<String, String[]> getParameterMap() {
        return transformed_parameters.keySet()
          .stream()
          .collect(Collectors.toMap(key -> key, key -> transformed_parameters.get(key)
              .toArray(new String[0]),
            (e1, e2) -> e1, LinkedHashMap::new));

      }

      @Override
      public Enumeration<String> getParameterNames() {
        return super.getParameterNames();
      }

      @Override
      public String[] getParameterValues(String name) {
        Collection<String> values = getParameterValuesAsList(name);
        return values.toArray(new String[0]);
      }

      private Collection<String> getParameterValuesAsList(String name) {
        Validate.notNull(name, "Parameter name must not be blank");
        Collection<String> result = transformed_parameters.get(name);
        return result != null ? result : new ArrayList<>(0);
      }
    };
  }

  /**
   * @return original {@link HttpServletRequest} containing inputs from client
   * request.
   */
  HttpServletRequest getOriginalHttpServletRequest() {
    return this.servletRequest;
  }

  /**
   * @param inPath {@link Path} for which original search request single value is
   *               required.
   * @return Original value from original HttpServletRequest for given
   * {@link Path} if available, <code>null</code> otherwise
   */
  public String getSingleValue(Path inPath) {
    return Optional.ofNullable(inPath).map(
      path -> Optional.ofNullable(original_parameters.get(findRequestParameterNameFromPath(inPath)))
        .flatMap(it -> it.stream().findFirst()).orElse(
          Optional.ofNullable(original_parameters.get(inPath.toString()))
            .flatMap(it -> it.stream().findFirst()).orElse(null)
        )
    ).orElse(null);
  }

  /**
   * @param inPath {@link Path} for which original search request all values are
   *               required.
   * @return Original values as {@link Array} of String from original
   * HttpServletRequest for given {@link Path} if available,
   * <code>null</code> otherwise
   */
  public String[] getAllValues(Path inPath) {
    return Optional.ofNullable(Optional.ofNullable(inPath)
        .map(p -> this.original_parameters.get(findRequestParameterNameFromPath(inPath)))
        .map(it -> it.toArray(new String[0]))
        .orElseGet(() -> {
          if (inPath == null) {
            throw new IllegalArgumentException("inPath cannot be null");
          }
          return Optional.ofNullable(this.original_parameters.get(inPath.toString()))
            .map(it -> it.toArray(new String[0])).orElse(null);
        }))
      .orElseGet(() -> ExpressionProviderFactory.findAlias(inPath)
        .map(this.original_parameters::get)
        .map(it -> it.toArray(new String[0]))
        .orElse(null));
  }

  /*
   * Internal utility function to create actual search parameter name in
   * request originating from request since provided path starts from root.
   * notation unlike request parameter path which starts after root.
   */
  private String findRequestParameterNameFromPath(Path inPath) {
    Validate.notNull(inPath, "Input path must not be null to lookup original request parameter value");
    Validate.isTrue(inPath.getRoot()
      .getType()
      .equals(this.root.getType()), "Mismatch in type root in path and current context");
    return StringUtils.replace(inPath.toString(), this.root + ".", StringUtils.EMPTY, 1);
  }

  /*
   * Utility function that strips the provided input from all operators and
   * returns true value of input
   */
  private String extractTrueValue(String input) {
    if (StringUtils.isNotBlank(input)) {
      if (ExpressionProvider.isOperator(input)
        .isPresent()) {
        return extractTrueValue(
          new OperatorAndValue(input, Arrays.asList(Operator.values()), null).getValue());
      } else {
        return input;
      }

    }
    return StringUtils.EMPTY;
  }
}
