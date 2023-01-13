package org.ughklirn.loggerlogging.view.layout.pattern;

import org.ughklirn.loggerlogging.model.LogEvent;

public class ThreadIdPatternConverter implements PatternConverter {

  @Override
  public void format(LogEvent event, StringBuilder buffer) {
    buffer.append(event.getThreadId());
  }

  @Override
  public String getName() {
    return "ThreadId";
  }
}
