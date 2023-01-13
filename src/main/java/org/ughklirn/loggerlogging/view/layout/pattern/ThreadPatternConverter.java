package org.ughklirn.loggerlogging.view.layout.pattern;

import org.ughklirn.loggerlogging.model.LogEvent;

public class ThreadPatternConverter implements PatternConverter {

  @Override
  public void format(LogEvent event, StringBuilder buffer) {
    String threadName = event.getThreadName();
    buffer.append(threadName != null ? threadName : "");
  }

  @Override
  public String getName() {
    return "Thread";
  }
}
