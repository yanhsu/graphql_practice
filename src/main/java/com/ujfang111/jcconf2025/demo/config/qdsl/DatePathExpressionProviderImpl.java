package com.ujfang111.jcconf2025.demo.config.qdsl;

import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.DatePath;
import org.apache.commons.lang3.Validate;

import java.time.LocalDate;
import java.util.Arrays;

@SuppressWarnings({"unchecked", "rawtypes", "ResultOfMethodCallIgnored"})
class DatePathExpressionProviderImpl extends BaseExpressionProvider<DatePath> {

  private static final String INVALID_DATE_VALUE = "Invalid date value";

  public DatePathExpressionProviderImpl() {
    super(Arrays.asList(Operator.IS_NULL, Operator.IS_NOT_NULL, Operator.EQUAL, Operator.NOT_EQUAL, Operator.GREATER_THAN, Operator.GREATER_THAN_OR_EQUAL,
      Operator.LESS_THAN, Operator.LESS_THAN_OR_EQUAL));
  }

  @Override
  protected String getStringValue(DatePath path, Object value) {
    return value.toString();
  }

  @Override
  protected BooleanExpression isNull(DatePath path) {
    return path.isNull();
  }

  @Override
  protected BooleanExpression isNotNull(DatePath path) {
    return path.isNotNull();
  }

  @Override
  protected BooleanExpression eq(DatePath path, String value, boolean ignoreCase) {
    Validate.isTrue(isDate(value), INVALID_DATE_VALUE);
    return path.eq(convertToDate(value));
  }

  @Override
  protected BooleanExpression ne(DatePath path, String value, boolean ignoreCase) {
    Validate.isTrue(isDate(value), INVALID_DATE_VALUE);
    return path.ne(convertToDate(value));
  }

  @Override
  protected BooleanExpression contains(DatePath path, String value, boolean ignoreCase) {
    throw new UnsupportedOperationException("Datetime can't be searched using contains operator");
  }

  @Override
  protected BooleanExpression startsWith(DatePath path, String value, boolean ignoreCase) {
    throw new UnsupportedOperationException("Datetime can't be searched using startsWith operator");
  }

  @Override
  protected BooleanExpression endsWith(DatePath path, String value, boolean ignoreCase) {
    throw new UnsupportedOperationException("Datetime can't be searched using endsWith operator");
  }

  @Override
  protected BooleanExpression matches(DatePath path, String value) {
    throw new UnsupportedOperationException("Datetime can't be searched using matches operator");
  }

  @Override
  protected BooleanExpression gt(DatePath path, String value) {
    Validate.isTrue(isDate(value), INVALID_DATE_VALUE);
    return path.gt(convertToDate(value));
  }

  @Override
  protected BooleanExpression gte(DatePath path, String value) {
    Validate.isTrue(isDate(value), INVALID_DATE_VALUE);
    return path.goe(convertToDate(value));
  }

  @Override
  protected BooleanExpression lt(DatePath path, String value) {
    Validate.isTrue(isDate(value), INVALID_DATE_VALUE);
    return path.lt(convertToDate(value));
  }

  @Override
  protected BooleanExpression lte(DatePath path, String value) {
    Validate.isTrue(isDate(value), INVALID_DATE_VALUE);
    return path.loe(convertToDate(value));
  }

  private boolean isDate(String dateString) {
    try {
      // use the same conversion as used by the Conversion service
      LocalDate.parse(dateString);
      return true;
    } catch (IllegalArgumentException iae) {
      return false;
    }
  }

  private LocalDate convertToDate(String dateString) {
    // use the same conversion as used by the Conversion service
    return LocalDate.parse(dateString);
  }
}
