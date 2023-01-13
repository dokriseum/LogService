package org.ughklirn.loggerlogging.view.filter;

import java.util.Objects;
import org.ughklirn.loggerlogging.model.LogEvent;
import org.ughklirn.loggerlogging.model.LogLevel;
import org.ughklirn.loggerlogging.model.Marker;
import org.ughklirn.loggerlogging.model.Message;
import org.ughklirn.loggerlogging.view.FilterResult;

public class ThresholdFilter extends AbstractFilter {

  private final LogLevel threshold;

  public ThresholdFilter(LogLevel threshold) {
    this.threshold = Objects.requireNonNull(threshold, "threshold");
  }

  public LogLevel getThreshold() { return threshold; }

  @Override
  public FilterResult filter(LogEvent event) {
    if (event == null || event.getLevel() == null) {
      return chain(FilterResult.DENY, event);
    }
    FilterResult result = event.getLevel().isMoreSpecificThan(threshold)
                              ? FilterResult.ACCEPT
                              : FilterResult.DENY;
    return chain(result, event);
  }

  @Override
  public FilterResult filter(LogLevel level, Marker marker, Message message,
                             Throwable thrown) {
    if (level == null) {
      return chain(FilterResult.DENY, level, marker, message, thrown);
    }
    FilterResult result = level.isMoreSpecificThan(threshold)
                              ? FilterResult.ACCEPT
                              : FilterResult.DENY;
    return chain(result, level, marker, message, thrown);
  }
}
