package com.ujfang111.jcconf2025.demo.config.qdsl;

import lombok.Getter;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.Validate;
import org.apache.commons.lang3.builder.ToStringBuilder;

import java.util.Collection;

/**
 * Utility class that extracts Operator and Value using the list of supplied {@link Operator}
 */
@Getter
public class OperatorAndValue {


  private Operator operator;

  private String value;

  /**
   * Constructor
   * <p>
   * Leans towards selecting picking case-insensitive Operation.
   *
   * @param input           Input String (search parameter's, usually an attribute, value)
   * @param in_operators    Input list of operators to be used to check for operator
   * @param defaultOperator Default Operator if the supplied input string doesn't have any operator
   */
  public OperatorAndValue(final String input, final Collection<Operator> in_operators,
      final Operator defaultOperator) {
    Validate.isTrue(StringUtils.isNotBlank(input), "Input string cannot be blank");
    Validate.isTrue(CollectionUtils.isNotEmpty(in_operators), "Input operators must not be empty");
    this.operator = null;
    this.value = StringUtils.trim(input);
    for (final Operator op : in_operators) {
      if (ExpressionProvider.isOperator(op, input)) {
        this.operator = op;
        this.value = StringUtils.substringBeforeLast(StringUtils.substringAfter(input,
                op + ExpressionProvider.OPERATOR_VALUE_DELIMITER_PREFIX),
            ExpressionProvider.OPERATOR_VALUE_DELIMITER_SUFFIX);

        break;
      }
    }

    if (this.operator == null) {
      this.operator = defaultOperator;
    }
  }

  @Override
  public String toString() {
    return new ToStringBuilder(this).append("operator", operator).append("value", value).toString();
  }
}
