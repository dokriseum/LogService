package org.ughklirn.loggerlogging.view.layout.pattern;

import org.ughklirn.loggerlogging.model.LogEvent;

public class LocationPatternConverter implements PatternConverter {

  @Override
  public void format(LogEvent event, StringBuilder buffer) {
    StackTraceElement source = event.getSource();
    if (source != null) {
      buffer.append(source.getClassName());
      buffer.append('.');
      buffer.append(source.getMethodName());
      buffer.append('(');
      buffer.append(source.getFileName());
      buffer.append(':');
      buffer.append(source.getLineNumber());
      buffer.append(')');
    } else {
      buffer.append("?");
    }
  }

  @Override
  public String getName() {
    return "Location";
  }
}
