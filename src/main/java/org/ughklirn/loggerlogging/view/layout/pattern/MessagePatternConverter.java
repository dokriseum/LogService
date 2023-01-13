package org.ughklirn.loggerlogging.view.layout.pattern;

import org.ughklirn.loggerlogging.model.LogEvent;

public class MessagePatternConverter implements PatternConverter {

  @Override
  public void format(LogEvent event, StringBuilder buffer) {
    if (event.getMessage() != null) {
      buffer.append(event.getMessage().getFormattedMessage());
    }
  }

  @Override
  public String getName() {
    return "Message";
  }
}
