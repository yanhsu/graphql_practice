package com.ujfang111.jcconf2025.demo.config.qdsl.support;

public interface QuerydslHttpRequestContextHolderStrategy {

  /**
   * Clears the current context.
   */
  void clearContext();

  /**
   * Obtains the current context.
   *
   * @return a context if available, <code>null</code> otherwise.
   */
  QuerydslHttpRequestContext getContext();

  /**
   * Sets the current context.
   *
   * @param context to the new argument (should never be <code>null</code>,
   *                although implementations must check if <code>null</code> has
   *                been passed and throw an <code>IllegalArgumentException</code>
   *                in such cases)
   */
  void setContext(QuerydslHttpRequestContext context);

}
