package org.ughklirn.loggerlogging.view.layout.pattern;

import org.ughklirn.loggerlogging.model.LogEvent;

public class LineSeparatorPatternConverter implements PatternConverter {

  private static final String LINE_SEPARATOR = System.lineSeparator();

  @Override
  public void format(LogEvent event, StringBuilder buffer) {
    buffer.append(LINE_SEPARATOR);
  }

  @Override
  public String getName() {
    return "LineSeparator";
  }
}
