package org.ughklirn.loggerlogging.model;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.ughklirn.loggerlogging.context.MDC;
import org.ughklirn.loggerlogging.context.NDC;

public class DefaultLogEventFactory implements LogEventFactory {

  public static final DefaultLogEventFactory INSTANCE =
      new DefaultLogEventFactory();

  protected DefaultLogEventFactory() {}

  @Override
  public LogEvent createEvent(String loggerName, Marker marker, String fqcn,
                              LogLevel level, Message message,
                              Throwable thrown) {
    Thread currentThread = Thread.currentThread();
    Instant now = Instant.now();
    Map<String, String> contextMap = MDC.getCopyOfContextMap();
    List<String> contextStack = NDC.asList();
    StackTraceElement source = findSource(fqcn);

    return LogEvent.builder()
        .setTimestamp(now.toEpochMilli())
        .setInstant(now)
        .setLevel(level)
        .setMessage(message)
        .setLoggerName(loggerName)
        .setThreadName(currentThread.getName())
        .setThreadId(currentThread.getId())
        .setThrown(thrown)
        .setMarker(marker)
        .setLoggerFqcn(fqcn)
        .setContextMap(contextMap)
        .setContextStack(contextStack)
        .setSource(source)
        .build();
  }

  private static StackTraceElement findSource(String fqcn) {
    StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
    boolean loggerFrameSeen = false;

    for (StackTraceElement frame : stackTrace) {
      String className = frame.getClassName();
      if (!loggerFrameSeen) {
        if (className.equals(fqcn)) {
          loggerFrameSeen = true;
        }
        continue;
      }
      if (!className.equals(fqcn)) {
        return frame;
      }
    }
    return null;
  }
}
