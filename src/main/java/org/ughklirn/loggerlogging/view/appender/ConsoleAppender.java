package org.ughklirn.loggerlogging.view.appender;

import java.io.PrintStream;
import org.ughklirn.loggerlogging.model.LogEvent;
import org.ughklirn.loggerlogging.view.AppenderBase;
import org.ughklirn.loggerlogging.view.Filter;
import org.ughklirn.loggerlogging.view.Layout;
import org.ughklirn.loggerlogging.view.layout.PatternLayout;

public class ConsoleAppender extends AppenderBase {

  public enum Target { SYSTEM_OUT, SYSTEM_ERR }

  private final Target target;

  public ConsoleAppender(String name) {
    this(name, new PatternLayout(), null, true, Target.SYSTEM_OUT);
  }

  public ConsoleAppender(String name, Layout layout) {
    this(name, layout, null, true, Target.SYSTEM_OUT);
  }

  public ConsoleAppender(String name, Layout layout, Filter filter,
                         boolean ignoreExceptions, Target target) {
    super(name, layout, filter, ignoreExceptions);
    this.target = target != null ? target : Target.SYSTEM_OUT;
  }

  public Target getTarget() { return target; }

  @Override
  protected void doAppend(LogEvent event) {
    Layout layout = getLayout();
    PrintStream stream = target == Target.SYSTEM_ERR ? System.err : System.out;
    if (layout == null) {
      String rendered = String.valueOf(
          event.getMessage() != null ? event.getMessage().getFormattedMessage()
                                     : "");
      if (!rendered.endsWith(System.lineSeparator())) {
        rendered = rendered + System.lineSeparator();
      }
      stream.print(rendered);
      return;
    }

    if (layout.getContentType().startsWith("text/")) {
      String rendered = layout.toSerializable(event);
      if (!rendered.endsWith(System.lineSeparator())) {
        rendered = rendered + System.lineSeparator();
      }
      stream.print(rendered);
      return;
    }

    byte[] bytes = layout.toByteArray(event);
    stream.write(bytes, 0, bytes.length);
    stream.println();
  }
}
