package com.ujfang111.jcconf2025.demo.config.qdsl;

import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.StringPath;

import java.util.Arrays;

class StringPathExpressionProviderImpl extends BaseExpressionProvider<StringPath> {

  public StringPathExpressionProviderImpl() {
    super(Arrays.asList(Operator.IS_NULL, Operator.IS_NOT_NULL, Operator.EQUAL, Operator.NOT_EQUAL, Operator.CONTAINS, Operator.STARTS_WITH, Operator.STARTSWITH, Operator.ENDS_WITH, Operator.ENDSWITH, Operator.NOT, Operator.MATCHES, Operator.CASE_IGNORE));
  }

  @Override
  @SuppressWarnings("unchecked")
  protected <S extends String> S getStringValue(StringPath path, Object value) {
    return (S) value.toString();
  }

  @Override
  protected BooleanExpression isNull(StringPath path) {
    return path.isNull();
  }

  @Override
  protected BooleanExpression isNotNull(StringPath path) {
    return path.isNotNull();
  }

  @Override
  protected BooleanExpression eq(StringPath path, String value, boolean ignoreCase) {
    return ignoreCase ? path.equalsIgnoreCase(value) : path.eq(value);
  }

  @Override
  protected BooleanExpression ne(StringPath path, String value, boolean ignoreCase) {
    return ignoreCase ? path.notEqualsIgnoreCase(value) : path.ne(value);
  }

  @Override
  protected BooleanExpression contains(StringPath path, String value, boolean ignoreCase) {
    return ignoreCase ? path.containsIgnoreCase(value) : path.contains(value);
  }

  @Override
  protected BooleanExpression startsWith(StringPath path, String value, boolean ignoreCase) {
    return ignoreCase ? path.startsWithIgnoreCase(value) : path.startsWith(value);
  }

  @Override
  protected BooleanExpression endsWith(StringPath path, String value, boolean ignoreCase) {
    return ignoreCase ? path.endsWithIgnoreCase(value) : path.endsWith(value);
  }

  @Override
  protected BooleanExpression matches(StringPath path, String value) {
    return path.matches(value);
  }

  @Override
  protected BooleanExpression gt(StringPath path, String value) {
    throw new UnsupportedOperationException("String value can't be searched using gt operator");
  }

  @Override
  protected BooleanExpression gte(StringPath path, String value) {
    throw new UnsupportedOperationException("String value can't be searched using gte operator");
  }

  @Override
  protected BooleanExpression lt(StringPath path, String value) {
    throw new UnsupportedOperationException("String value can't be searched using lt operator");
  }

  @Override
  protected BooleanExpression lte(StringPath path, String value) {
    throw new UnsupportedOperationException("String value can't be searched using lte operator");
  }
}
