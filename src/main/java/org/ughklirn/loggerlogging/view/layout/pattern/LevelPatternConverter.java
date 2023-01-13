package org.ughklirn.loggerlogging.view.layout.pattern;

import org.ughklirn.loggerlogging.model.LogEvent;

public class LevelPatternConverter implements PatternConverter {

  @Override
  public void format(LogEvent event, StringBuilder buffer) {
    buffer.append(event.getLevel() != null ? event.getLevel().name() : "OFF");
  }

  @Override
  public String getName() {
    return "Level";
  }
}
