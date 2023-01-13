package org.ughklirn.loggerlogging.view.layout.pattern;

import org.ughklirn.loggerlogging.model.LogEvent;

public class MarkerPatternConverter implements PatternConverter {

  @Override
  public void format(LogEvent event, StringBuilder buffer) {
    if (event.getMarker() != null) {
      buffer.append(event.getMarker().getName());
    }
  }

  @Override
  public String getName() {
    return "Marker";
  }
}
