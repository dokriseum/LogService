package org.ughklirn.loggerlogging.view.layout.pattern;

import org.ughklirn.loggerlogging.model.LogEvent;

public interface PatternConverter {
  void format(LogEvent event, StringBuilder buffer);
  String getName();
}
