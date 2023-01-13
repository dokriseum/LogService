package org.ughklirn.loggerlogging.view.layout.pattern;

import org.ughklirn.loggerlogging.model.LogEvent;

public class LinePatternConverter implements PatternConverter {

  @Override
  public void format(LogEvent event, StringBuilder buffer) {
    StackTraceElement source = event.getSource();
    if (source != null) {
      buffer.append(source.getLineNumber());
    } else {
      buffer.append("?");
    }
  }

  @Override
  public String getName() {
    return "Line";
  }
}
