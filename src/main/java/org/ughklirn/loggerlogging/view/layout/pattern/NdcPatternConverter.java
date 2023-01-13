package org.ughklirn.loggerlogging.view.layout.pattern;

import java.util.List;
import java.util.StringJoiner;
import org.ughklirn.loggerlogging.model.LogEvent;

public class NdcPatternConverter implements PatternConverter {

  @Override
  public void format(LogEvent event, StringBuilder buffer) {
    List<String> contextStack = event.getContextStack();
    if (contextStack == null || contextStack.isEmpty()) {
      buffer.append("[]");
      return;
    }

    StringJoiner joiner = new StringJoiner(", ", "[", "]");
    for (String element : contextStack) {
      joiner.add(element);
    }
    buffer.append(joiner);
  }

  @Override
  public String getName() {
    return "NDC";
  }
}
