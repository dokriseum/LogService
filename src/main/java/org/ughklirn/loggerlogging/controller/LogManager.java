package org.ughklirn.loggerlogging.controller;

import java.util.concurrent.atomic.AtomicReference;
import org.ughklirn.loggerlogging.model.config.Configuration;

public final class LogManager {

  public static final String ROOT_LOGGER_NAME = "";

  private static final AtomicReference<LoggerContext> CONTEXT =
      new AtomicReference<>(new LoggerContext());

  private LogManager() {}

  public static Logger get(Class<?> type) { return getLogger(type); }

  public static Logger getLogger(Class<?> type) {
    return getContext().getLogger(type);
  }

  public static Logger get(String name) { return getLogger(name); }

  public static Logger getLogger(String name) {
    return getContext().getLogger(name);
  }

  public static Logger root() { return getRootLogger(); }

  public static Logger getRootLogger() {
    return getContext().getLogger(ROOT_LOGGER_NAME);
  }

  public static LoggerContext getContext() { return CONTEXT.get(); }

  public static void setContext(LoggerContext context) {
    LoggerContext previous = CONTEXT.getAndSet(context);
    if (previous != null && previous != context) {
      previous.shutdown();
    }
  }

  public static void configure(Configuration configuration) {
    getContext().setConfiguration(configuration);
  }

  public static void shutdown() { getContext().shutdown(); }
}
