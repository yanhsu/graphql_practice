package com.ujfang111.jcconf2025.demo.config.qdsl.support;

import org.apache.commons.lang3.Validate;

public class ThreadLocalQuerydslHttpRequestContextHolderStrategy implements QuerydslHttpRequestContextHolderStrategy {

  private final ThreadLocal<QuerydslHttpRequestContext> holder;

  /**
   * Constructor
   *
   * @param inheritable dictates whether a {@link InheritableThreadLocal} will be used
   *                    if this argument value is <code>true</code> or else a
   *                    {@link ThreadLocal} is used in case of <code>false</code>
   *                    value.
   */
  public ThreadLocalQuerydslHttpRequestContextHolderStrategy(boolean inheritable) {
    holder = inheritable ? new InheritableThreadLocal<>() : new ThreadLocal<>();
  }

  @Override
  public void clearContext() {
    this.holder.remove();
  }

  @Override
  public QuerydslHttpRequestContext getContext() {
    return this.holder.get();
  }

  @Override
  public void setContext(QuerydslHttpRequestContext context) {
    Validate.notNull(context, "Supplied context is null");
    this.holder.set(context);
  }
}
