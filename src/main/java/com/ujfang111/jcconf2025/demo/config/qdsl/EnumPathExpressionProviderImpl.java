package com.ujfang111.jcconf2025.demo.config.qdsl;

import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.EnumPath;

import java.util.Arrays;

@SuppressWarnings({"unchecked", "rawtypes"})
class EnumPathExpressionProviderImpl extends BaseExpressionProvider<EnumPath> {

  EnumPathExpressionProviderImpl() {
    super(Arrays.asList(Operator.IS_NULL, Operator.IS_NOT_NULL, Operator.EQUAL, Operator.NOT_EQUAL, Operator.NOT));
  }

  @Override
  protected <S extends String> S getStringValue(EnumPath path, Object value) {
    if (Enum.class.isAssignableFrom(value.getClass())) {
      return (S) ((Enum) value).name();
    }

    return (S) value.toString();
  }

  @Override
  protected BooleanExpression isNull(EnumPath path) {
    return path.isNull();
  }

  @Override
  protected BooleanExpression isNotNull(EnumPath path) {
    return path.isNotNull();
  }

  @Override
  protected BooleanExpression eq(EnumPath path, String value, boolean ignoreCase) {
    return path.eq(Enum.valueOf(path.getType(), value));
  }

  @Override
  protected BooleanExpression ne(EnumPath path, String value, boolean ignoreCase) {
    return path.ne(Enum.valueOf(path.getType(), value));
  }

  @Override
  protected BooleanExpression contains(EnumPath path, String value, boolean ignoreCase) {
    throw new UnsupportedOperationException("Enum value can't be searched using contains operator");
  }

  @Override
  protected BooleanExpression startsWith(EnumPath path, String value, boolean ignoreCase) {
    throw new UnsupportedOperationException("Enum value can't be searched using startsWith operator");
  }

  @Override
  protected BooleanExpression endsWith(EnumPath path, String value, boolean ignoreCase) {
    throw new UnsupportedOperationException("Enum value can't be searched using endsWith operator");
  }

  @Override
  protected BooleanExpression matches(EnumPath path, String value) {
    throw new UnsupportedOperationException("Enum value can't be searched using matches operator");
  }

  @Override
  protected BooleanExpression gt(EnumPath path, String value) {
    throw new UnsupportedOperationException("Enum value can't be searched using gt operator");
  }

  @Override
  protected BooleanExpression gte(EnumPath path, String value) {
    throw new UnsupportedOperationException("Enum value can't be searched using gte operator");
  }

  @Override
  protected BooleanExpression lt(EnumPath path, String value) {
    throw new UnsupportedOperationException("Enum value can't be searched using lt operator");
  }

  @Override
  protected BooleanExpression lte(EnumPath path, String value) {
    throw new UnsupportedOperationException("Enum value can't be searched using lte operator");
  }
}
