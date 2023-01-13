package org.ughklirn.loggerlogging.view.filter;

import org.ughklirn.loggerlogging.model.LogEvent;
import org.ughklirn.loggerlogging.model.LogLevel;
import org.ughklirn.loggerlogging.model.Marker;
import org.ughklirn.loggerlogging.model.Message;
import org.ughklirn.loggerlogging.view.FilterResult;

public class MarkerFilter extends AbstractFilter {

  private final String markerName;
  private final boolean allowParents;

  public MarkerFilter(String markerName, boolean allowParents) {
    if (markerName == null || markerName.trim().isEmpty()) {
      throw new IllegalArgumentException("markerName must not be blank");
    }
    this.markerName = markerName.trim();
    this.allowParents = allowParents;
  }

  @Override
  public FilterResult filter(LogEvent event) {
    return chain(evaluate(event != null ? event.getMarker() : null), event);
  }

  @Override
  public FilterResult filter(LogLevel level, Marker marker, Message message,
                             Throwable thrown) {
    return chain(evaluate(marker), level, marker, message, thrown);
  }

  private FilterResult evaluate(Marker marker) {
    if (marker == null) {
      return FilterResult.DENY;
    }
    if (allowParents) {
      return marker.isInstanceOf(markerName) ? FilterResult.ACCEPT
                                             : FilterResult.DENY;
    }
    return markerName.equals(marker.getName()) ? FilterResult.ACCEPT
                                               : FilterResult.DENY;
  }
}
