package org.ughklirn.loggerlogging.view.layout.pattern;

import java.io.PrintWriter;
import java.io.StringWriter;
import org.ughklirn.loggerlogging.model.LogEvent;

public class RootExceptionPatternConverter implements PatternConverter {

  @Override
  public void format(LogEvent event, StringBuilder buffer) {
    Throwable thrown = event.getThrown();
    if (thrown != null) {
      Throwable root = thrown;
      while (root.getCause() != null) {
        root = root.getCause();
      }

      StringWriter sw = new StringWriter();
      PrintWriter pw = new PrintWriter(sw);
      root.printStackTrace(pw);
      pw.flush();
      buffer.append(sw);
    }
  }

  @Override
  public String getName() {
    return "RootException";
  }
}
