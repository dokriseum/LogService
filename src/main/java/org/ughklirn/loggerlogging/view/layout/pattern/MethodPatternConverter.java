package org.ughklirn.loggerlogging.view.layout.pattern;

import org.ughklirn.loggerlogging.model.LogEvent;

public class MethodPatternConverter implements PatternConverter {

  @Override
  public void format(LogEvent event, StringBuilder buffer) {
    StackTraceElement source = event.getSource();
    if (source != null) {
      buffer.append(source.getMethodName());
    } else {
      buffer.append("?");
    }
  }

  @Override
  public String getName() {
    return "Method";
  }
}
