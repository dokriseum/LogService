package org.ughklirn.loggerlogging.view.layout.pattern;

import org.ughklirn.loggerlogging.model.LogEvent;

public class LoggerPatternConverter implements PatternConverter {

  private final int precision;

  public LoggerPatternConverter(String option) {
    int parsed = 0;
    if (option != null && !option.isEmpty()) {
      try {
        parsed = Integer.parseInt(option.trim());
      } catch (NumberFormatException e) {
        parsed = 0;
      }
    }
    this.precision = parsed;
  }

  @Override
  public void format(LogEvent event, StringBuilder buffer) {
    String loggerName = event.getLoggerName();
    if (loggerName == null) {
      buffer.append("");
      return;
    }

    if (precision <= 0) {
      buffer.append(loggerName);
    } else {
      String[] segments = loggerName.split("\\.");
      if (precision >= segments.length) {
        buffer.append(loggerName);
      } else {
        StringBuilder result = new StringBuilder();
        int start = segments.length - precision;
        for (int i = start; i < segments.length; i++) {
          if (i > start) {
            result.append('.');
          }
          result.append(segments[i]);
        }
        buffer.append(result);
      }
    }
  }

  @Override
  public String getName() {
    return "Logger";
  }
}
