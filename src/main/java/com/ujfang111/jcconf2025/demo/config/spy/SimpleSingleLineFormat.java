package com.ujfang111.jcconf2025.demo.config.spy;

import com.p6spy.engine.spy.appender.MessageFormattingStrategy;
import org.apache.commons.lang3.StringUtils;

import static java.lang.String.format;

public class SimpleSingleLineFormat implements MessageFormattingStrategy {
  @Override
  public String formatMessage(int connectionId, String now, long elapsed, String category,
      String prepared, String sql, String url) {
    return format("[conn:%d] %s (%d ms)", connectionId, StringUtils.isEmpty(sql) ? prepared : sql,
        elapsed);
  }
}
