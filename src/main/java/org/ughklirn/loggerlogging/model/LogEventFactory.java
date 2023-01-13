package org.ughklirn.loggerlogging.model;

public interface LogEventFactory {

  LogEvent createEvent(String loggerName, Marker marker, String fqcn,
                       LogLevel level, Message message, Throwable thrown);
}
