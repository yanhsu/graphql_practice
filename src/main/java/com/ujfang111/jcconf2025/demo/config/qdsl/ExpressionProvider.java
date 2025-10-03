package com.ujfang111.jcconf2025.demo.config.qdsl;

import com.querydsl.core.types.Path;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import org.apache.commons.lang3.StringUtils;

import java.util.Optional;

@SuppressWarnings("rawtypes")
public interface ExpressionProvider<P extends Path, V> {

  /**
   * Provides a operator value delimiter prefix for when explicit delimiter is provided.
   * for e.g. operator(value)
   */
  String OPERATOR_VALUE_DELIMITER_PREFIX = "(";
  /**
   * Provides a operator value delimiter suffix for when explicit delimiter is provided.
   * for e.g. operator(value)
   */
  String OPERATOR_VALUE_DELIMITER_SUFFIX = ")";


  /**
   * Method establishes contract to retrieve a predicate based on implementation specific logic's processing of
   * supplied value(s).
   * <p>
   * Default implementation delegates to {@link #getExpression(Path, Object)}
   * </p>
   *
   * @param path  Q Path <code>Path</code> for which expression is to be formed using supplied <code>value</code>
   * @param value Input value <code>value(s)</code> to be used to form expression, this can be a primitive or a collection of values but must not be wrapped in {@link Optional}
   * @return {@link Optional} of {@link Predicate} based on provided value.
   */
  default Optional<Predicate> getPredicate(P path, V value) {
    return this.getExpression(path, value)
      .map(Predicate.class::cast);
  }

  /**
   * Method establishes the contract to retrieve a {@link BooleanExpression} based on implementation specific
   * logic's processing of supplied value(s).
   * <p>
   * Default implementation returns an empty Optional.
   * </p>
   *
   * @param path  Q Path <code>Path</code> for which expression is to be formed using supplied <code>value</code>
   * @param value Input value <code>value(s)</code> to be used to form expression, this can be a primitive or a collection of values but must not be wrapped in {@link Optional}
   * @return {@link Optional} of {@link BooleanExpression} based on provided value.
   * @throws UnsupportedOperationException if an operator is used in unsupported order or on unsupported digits
   *                                       (for example, startWith operator being used on String values)
   */
  default Optional<BooleanExpression> getExpression(P path, V value) {
    return Optional.empty();
  }


  /**
   * Utility function to check if provided value starts with an Operator.
   * Compares against all available Operators.
   *
   * @param value input string to check for Operator
   * @return <code>Operator</code> if supplied String starts with an operator, <code>empty Optional</code> otherwise
   * @throws UnsupportedOperationException if an operator is used in unsupported order or on unsupported digits
   *                                       (for example, startWith operator being used on String values)
   */
  static <S extends String> Optional<Operator> isOperator(final S value) {
    return isOperator(Operator.values(), value);
  }

  /**
   * Utility function to check if provided value starts with an Operator.
   * Compares against provided operators.
   *
   * @param value     input string to check for Operator
   * @param operators List of operators to check against
   * @return <code>Operator</code> if supplied String starts with an operator, <code>empty Optional</code> otherwise
   * @throws UnsupportedOperationException if an operator is used in unsupported order or on unsupported digits
   *                                       (for example, startWith operator being used on String values)
   */
  static <S extends String> Optional<Operator> isOperator(Operator[] operators, final S value) {
    if (operators != null && StringUtils.isNotBlank(value)) {
      for (Operator operator : operators) {
        if (isOperator(operator, value)) {
          return Optional.of(operator);
        }
      }
    }
    return Optional.empty();
  }

  /**
   * Returns <code>true</code> if provided value is wrapped in supplied <code>operator</code>
   *
   * @param operator <code>Operator</code> to check for on provided value
   * @param value    <code>value</code> to check against if it's wrapped in provided <code>operator</code>
   * @return <code>true</code> if provided value is wrapped in supplied <code>operator</code>, <code>false</code> otherwise
   */
  static boolean isOperator(Operator operator, final String value) {
    return value.startsWith(operator.toString() + OPERATOR_VALUE_DELIMITER_PREFIX) && value.endsWith(
      OPERATOR_VALUE_DELIMITER_SUFFIX);
  }

  /**
   * Utility method which validates proper ordering and opening/closing delimiters of operators on supplied <code>value</code>
   *
   * @param value <code>value</code> to check for proper composition
   * @throws IllegalArgumentException if an invalid composition is found in provided <code>value</code>
   */
  static void validateComposition(final String value) {
    if (StringUtils.isNotBlank(value) && isOperator(value).isPresent()) {
        int count = 0;
        int opening_bracket = OPERATOR_VALUE_DELIMITER_PREFIX.charAt(0);
        int closing_bracket = OPERATOR_VALUE_DELIMITER_SUFFIX.charAt(0);
        for (char c : value.toCharArray()) {
          if (c == opening_bracket)
            count++;
          else if (c == closing_bracket) {
            if (count <= 0) {
              throw new IllegalArgumentException("Malformed (bad-ordering) value: " + value);
            }
            count--;
          }
        }
        if (count != 0) {
          throw new IllegalArgumentException("Malformed (Incompletely closed) value: " + value);
        }
    }
  }
}
