package org.ughklirn.loggerlogging.simple;

import org.ughklirn.loggerlogging.config.Setup;
import org.ughklirn.loggerlogging.controller.LogManager;
import org.ughklirn.loggerlogging.controller.Logger;
import org.ughklirn.loggerlogging.model.LogLevel;
import org.ughklirn.loggerlogging.model.config.ConfigurationSource;

public final class Logs {

  private Logs() {}

  public static void init() { init(LogLevel.INFO); }

  public static void init(LogLevel rootLevel) { Setup.defaults(rootLevel); }

  public static void initFromProperties(String resourcePath) {
    if (resourcePath == null || resourcePath.trim().isEmpty()) {
      throw new IllegalArgumentException("resourcePath must not be blank");
    }
    Setup.properties(ConfigurationSource.fromResource(resourcePath.trim()));
  }

  public static Logger get(Class<?> type) { return LogManager.get(type); }

  public static Logger get(String name) { return LogManager.get(name); }

  public static Logger root() { return LogManager.root(); }

  public static void shutdown() { LogManager.shutdown(); }
}
