package com.ujfang111.jcconf2025.demo.config.qdsl;

import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.DateTimePath;
import com.ujfang111.jcconf2025.demo.common.date.DateUtils;
import org.apache.commons.lang3.Validate;

import java.time.LocalDateTime;
import java.util.Arrays;

import static com.ujfang111.jcconf2025.demo.common.date.StaticDateTimeFormatter.*;

@SuppressWarnings({"unchecked", "rawtypes", "ResultOfMethodCallIgnored"})
class DateTimePathExpressionProviderImpl extends BaseExpressionProvider<DateTimePath> {

  private static final String INVALID_DATE_VALUE = "Invalid date value";

  public DateTimePathExpressionProviderImpl() {
    super(Arrays.asList(Operator.IS_NULL, Operator.IS_NOT_NULL, Operator.EQUAL, Operator.NOT_EQUAL,
        Operator.GREATER_THAN, Operator.GREATER_THAN_OR_EQUAL, Operator.LESS_THAN,
        Operator.LESS_THAN_OR_EQUAL));
  }

  @Override
  protected String getStringValue(DateTimePath path, Object value) {
    return value.toString();
  }

  @Override
  protected BooleanExpression isNull(DateTimePath path) {
    return path.isNull();
  }

  @Override
  protected BooleanExpression isNotNull(DateTimePath path) {
    return path.isNotNull();
  }

  @Override
  protected BooleanExpression eq(DateTimePath path, String value, boolean ignoreCase) {
    Validate.isTrue(isDate(value), INVALID_DATE_VALUE);
    return path.eq(convertToDate(value));
  }

  @Override
  protected BooleanExpression ne(DateTimePath path, String value, boolean ignoreCase) {
    Validate.isTrue(isDate(value), INVALID_DATE_VALUE);
    return path.ne(convertToDate(value));
  }

  @Override
  protected BooleanExpression contains(DateTimePath path, String value, boolean ignoreCase) {
    throw new UnsupportedOperationException("Datetime can't be searched using contains operator");
  }

  @Override
  protected BooleanExpression startsWith(DateTimePath path, String value, boolean ignoreCase) {
    throw new UnsupportedOperationException("Datetime can't be searched using startsWith operator");
  }

  @Override
  protected BooleanExpression endsWith(DateTimePath path, String value, boolean ignoreCase) {
    throw new UnsupportedOperationException("Datetime can't be searched using endsWith operator");
  }

  @Override
  protected BooleanExpression matches(DateTimePath path, String value) {
    throw new UnsupportedOperationException("Datetime can't be searched using matches operator");
  }

  @Override
  protected BooleanExpression gt(DateTimePath path, String value) {
    Validate.isTrue(isDate(value), INVALID_DATE_VALUE);
    return path.gt(convertToDate(value));
  }

  @Override
  protected BooleanExpression gte(DateTimePath path, String value) {
    Validate.isTrue(isDate(value), INVALID_DATE_VALUE);
    return path.goe(convertToDate(value));
  }

  @Override
  protected BooleanExpression lt(DateTimePath path, String value) {
    Validate.isTrue(isDate(value), INVALID_DATE_VALUE);
    return path.lt(convertToDate(value));
  }

  @Override
  protected BooleanExpression lte(DateTimePath path, String value) {
    Validate.isTrue(isDate(value), INVALID_DATE_VALUE);
    return path.loe(convertToDate(value));
  }

  private boolean isDate(String dateString) {
    try {
      // use the same conversion as used by the Conversion service
      DateUtils.asLocalDateTime(dateString, ISO_LOCAL_DATE_TIME, YYYYMMDDHHMMSS,
          YYYYMMDD_WITH_DEFAULT_TIME, ISO_LOCAL_DATE_TIME_ZONE);
      return true;
    } catch (IllegalArgumentException iae) {
      return false;
    }
  }

  private LocalDateTime convertToDate(String dateString) {
    // use the same conversion as used by the Conversion service
    return DateUtils.asLocalDateTime(dateString, ISO_LOCAL_DATE_TIME, YYYYMMDDHHMMSS,
        YYYYMMDD_WITH_DEFAULT_TIME, ISO_LOCAL_DATE_TIME_ZONE);
  }
}
