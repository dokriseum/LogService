package org.ughklirn.loggerlogging.view.layout.pattern;

import java.io.PrintWriter;
import java.io.StringWriter;
import org.ughklirn.loggerlogging.model.LogEvent;

public class ThrowablePatternConverter implements PatternConverter {

  @Override
  public void format(LogEvent event, StringBuilder buffer) {
    Throwable thrown = event.getThrown();
    if (thrown != null) {
      StringWriter sw = new StringWriter();
      PrintWriter pw = new PrintWriter(sw);
      thrown.printStackTrace(pw);
      pw.flush();
      buffer.append(sw);
    }
  }

  @Override
  public String getName() {
    return "Throwable";
  }
}
