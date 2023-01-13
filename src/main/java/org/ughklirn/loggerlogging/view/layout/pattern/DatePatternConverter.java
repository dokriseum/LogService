package org.ughklirn.loggerlogging.view.layout.pattern;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import org.ughklirn.loggerlogging.model.LogEvent;

public class DatePatternConverter implements PatternConverter {

  private static final String DEFAULT_PATTERN = "yyyy-MM-dd HH:mm:ss,SSS";

  private final DateTimeFormatter formatter;

  public DatePatternConverter(String pattern) {
    String effectivePattern =
        (pattern == null || pattern.isEmpty()) ? DEFAULT_PATTERN : pattern;
    this.formatter = DateTimeFormatter.ofPattern(effectivePattern)
                         .withZone(ZoneId.systemDefault());
  }

  @Override
  public void format(LogEvent event, StringBuilder buffer) {
    Instant instant = event.getInstant() != null
                          ? event.getInstant()
                          : Instant.ofEpochMilli(event.getTimestamp());
    buffer.append(formatter.format(instant));
  }

  @Override
  public String getName() {
    return "Date";
  }
}
