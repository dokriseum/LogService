package org.ughklirn.loggerlogging.view.layout.pattern;

import java.util.Map;
import java.util.StringJoiner;
import java.util.TreeMap;
import org.ughklirn.loggerlogging.model.LogEvent;

public class MdcPatternConverter implements PatternConverter {

  private final String key;

  public MdcPatternConverter(String key) {
    this.key = (key != null && !key.isEmpty()) ? key : null;
  }

  @Override
  public void format(LogEvent event, StringBuilder buffer) {
    Map<String, String> contextMap = event.getContextMap();
    if (contextMap == null || contextMap.isEmpty()) {
      if (key == null) {
        buffer.append("{}");
      }
      return;
    }

    if (key != null) {
      String value = contextMap.get(key);
      if (value != null) {
        buffer.append(value);
      }
    } else {
      Map<String, String> sorted = new TreeMap<>(contextMap);
      StringJoiner joiner = new StringJoiner(", ", "{", "}");
      for (Map.Entry<String, String> entry : sorted.entrySet()) {
        joiner.add(entry.getKey() + "=" + entry.getValue());
      }
      buffer.append(joiner);
    }
  }

  @Override
  public String getName() {
    return "MDC";
  }
}
