package org.ughklirn.loggerlogging.slf4j;

import org.ughklirn.loggerlogging.controller.LogManager;
import org.ughklirn.loggerlogging.controller.Logger;

public final class Slf4jAdapterFactory {

  private Slf4jAdapterFactory() {}

  public static org.slf4j.Logger getLogger(String name) {
    Logger logger = LogManager.getLogger(name);
    return new Slf4jLoggerAdapter(logger);
  }

  public static org.slf4j.Logger getLogger(Class<?> type) {
    Logger logger = LogManager.getLogger(type);
    return new Slf4jLoggerAdapter(logger);
  }
}
