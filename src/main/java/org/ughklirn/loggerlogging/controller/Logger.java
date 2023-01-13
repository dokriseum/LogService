package org.ughklirn.loggerlogging.controller;

import java.util.function.Supplier;
import org.ughklirn.loggerlogging.model.LazyMessage;
import org.ughklirn.loggerlogging.model.LogLevel;
import org.ughklirn.loggerlogging.model.Marker;
import org.ughklirn.loggerlogging.model.Message;
import org.ughklirn.loggerlogging.model.ObjectMessage;
import org.ughklirn.loggerlogging.model.ParameterizedMessage;
import org.ughklirn.loggerlogging.model.SimpleMessage;

public interface Logger {

  String getName();

  boolean isEnabled(LogLevel level);

  boolean isEnabled(LogLevel level, Marker marker);

  void log(LogLevel level, Message message);

  void log(LogLevel level, Message message, Throwable thrown);

  void log(LogLevel level, Marker marker, Message message, Throwable thrown);

  default void log(LogLevel level, String message) {
    log(level, new SimpleMessage(message));
  }

  default void log(LogLevel level, String pattern, Object... arguments) {
    log(level, new ParameterizedMessage(pattern, arguments));
  }

  default void log(LogLevel level, Object value) {
    log(level, new ObjectMessage(value));
  }

  default void log(LogLevel level, Supplier<String> messageSupplier) {
    log(level, new LazyMessage(messageSupplier));
  }

  default void log(LogLevel level, String message, Throwable thrown) {
    log(level, new SimpleMessage(message), thrown);
  }

  default boolean isTraceEnabled() { return isEnabled(LogLevel.TRACE); }

  default boolean isDebugEnabled() { return isEnabled(LogLevel.DEBUG); }

  default boolean isInfoEnabled() { return isEnabled(LogLevel.INFO); }

  default boolean isWarnEnabled() { return isEnabled(LogLevel.WARN); }

  default boolean isErrorEnabled() { return isEnabled(LogLevel.ERROR); }

  default boolean isFatalEnabled() { return isEnabled(LogLevel.FATAL); }

  default void trace(String message) { log(LogLevel.TRACE, message); }

  default void trace(String pattern, Object... arguments) {
    log(LogLevel.TRACE, pattern, arguments);
  }

  default void trace(String message, Throwable thrown) {
    log(LogLevel.TRACE, message, thrown);
  }

  default void trace(Message message) { log(LogLevel.TRACE, message); }

  default void trace(Supplier<String> messageSupplier) {
    log(LogLevel.TRACE, messageSupplier);
  }

  default void debug(String message) { log(LogLevel.DEBUG, message); }

  default void debug(String pattern, Object... arguments) {
    log(LogLevel.DEBUG, pattern, arguments);
  }

  default void debug(String message, Throwable thrown) {
    log(LogLevel.DEBUG, message, thrown);
  }

  default void debug(Message message) { log(LogLevel.DEBUG, message); }

  default void debug(Supplier<String> messageSupplier) {
    log(LogLevel.DEBUG, messageSupplier);
  }

  default void info(String message) { log(LogLevel.INFO, message); }

  default void info(String pattern, Object... arguments) {
    log(LogLevel.INFO, pattern, arguments);
  }

  default void info(String message, Throwable thrown) {
    log(LogLevel.INFO, message, thrown);
  }

  default void info(Message message) { log(LogLevel.INFO, message); }

  default void info(Supplier<String> messageSupplier) {
    log(LogLevel.INFO, messageSupplier);
  }

  default void warn(String message) { log(LogLevel.WARN, message); }

  default void warn(String pattern, Object... arguments) {
    log(LogLevel.WARN, pattern, arguments);
  }

  default void warn(String message, Throwable thrown) {
    log(LogLevel.WARN, message, thrown);
  }

  default void warn(Message message) { log(LogLevel.WARN, message); }

  default void warn(Supplier<String> messageSupplier) {
    log(LogLevel.WARN, messageSupplier);
  }

  default void error(String message) { log(LogLevel.ERROR, message); }

  default void error(String pattern, Object... arguments) {
    log(LogLevel.ERROR, pattern, arguments);
  }

  default void error(String message, Throwable thrown) {
    log(LogLevel.ERROR, message, thrown);
  }

  default void error(Message message) { log(LogLevel.ERROR, message); }

  default void error(Supplier<String> messageSupplier) {
    log(LogLevel.ERROR, messageSupplier);
  }

  default void fatal(String message) { log(LogLevel.FATAL, message); }

  default void fatal(String pattern, Object... arguments) {
    log(LogLevel.FATAL, pattern, arguments);
  }

  default void fatal(String message, Throwable thrown) {
    log(LogLevel.FATAL, message, thrown);
  }

  default void fatal(Message message) { log(LogLevel.FATAL, message); }

  default void fatal(Supplier<String> messageSupplier) {
    log(LogLevel.FATAL, messageSupplier);
  }
}
