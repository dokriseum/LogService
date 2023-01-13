package org.ughklirn.loggerlogging.view.layout.pattern;

import org.ughklirn.loggerlogging.model.LogEvent;

public class LiteralPatternConverter implements PatternConverter {

  private final String literal;

  public LiteralPatternConverter(String literal) { this.literal = literal; }

  @Override
  public void format(LogEvent event, StringBuilder buffer) {
    buffer.append(literal);
  }

  @Override
  public String getName() {
    return "Literal";
  }
}
