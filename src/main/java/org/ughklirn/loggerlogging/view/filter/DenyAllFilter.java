package org.ughklirn.loggerlogging.view.filter;

import org.ughklirn.loggerlogging.model.LogEvent;
import org.ughklirn.loggerlogging.model.LogLevel;
import org.ughklirn.loggerlogging.model.Marker;
import org.ughklirn.loggerlogging.model.Message;
import org.ughklirn.loggerlogging.view.FilterResult;

public class DenyAllFilter extends AbstractFilter {

  @Override
  public FilterResult filter(LogEvent event) {
    return chain(FilterResult.DENY, event);
  }

  @Override
  public FilterResult filter(LogLevel level, Marker marker, Message message,
                             Throwable thrown) {
    return chain(FilterResult.DENY, level, marker, message, thrown);
  }
}
