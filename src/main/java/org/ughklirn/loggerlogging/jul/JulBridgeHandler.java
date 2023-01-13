package org.ughklirn.loggerlogging.jul;

import java.text.MessageFormat;
import java.util.logging.Handler;
import java.util.logging.LogRecord;
import org.ughklirn.loggerlogging.controller.LogManager;
import org.ughklirn.loggerlogging.controller.Logger;
import org.ughklirn.loggerlogging.model.LogLevel;
import org.ughklirn.loggerlogging.model.SimpleMessage;

public class JulBridgeHandler extends Handler {

  @Override
  public void publish(LogRecord record) {
    if (record == null || !isLoggable(record)) {
      return;
    }

    String loggerName =
        record.getLoggerName() != null ? record.getLoggerName() : "jul";
    Logger logger = LogManager.getLogger(loggerName);

    String message = formatRecordMessage(record);
    Throwable thrown = record.getThrown();

    logger.log(toLogLevel(record.getLevel()), new SimpleMessage(message),
               thrown);
  }

  @Override
  public void flush() {
    // no-op
  }

  @Override
  public void close() {
    // no-op
  }

  private static LogLevel toLogLevel(java.util.logging.Level level) {
    if (level == null) {
      return LogLevel.INFO;
    }

    int value = level.intValue();
    if (value >= java.util.logging.Level.SEVERE.intValue()) {
      return LogLevel.ERROR;
    }
    if (value >= java.util.logging.Level.WARNING.intValue()) {
      return LogLevel.WARN;
    }
    if (value >= java.util.logging.Level.INFO.intValue()) {
      return LogLevel.INFO;
    }
    if (value >= java.util.logging.Level.FINE.intValue()) {
      return LogLevel.DEBUG;
    }
    return LogLevel.TRACE;
  }

  private static String formatRecordMessage(LogRecord record) {
    if (record == null) {
      return null;
    }
    String message = record.getMessage();
    Object[] parameters = record.getParameters();
    if (message == null || parameters == null || parameters.length == 0) {
      return message;
    }
    try {
      return MessageFormat.format(message, parameters);
    } catch (IllegalArgumentException ignored) {
      return message;
    }
  }
}
