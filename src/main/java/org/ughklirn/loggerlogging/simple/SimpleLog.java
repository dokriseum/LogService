package org.ughklirn.loggerlogging.simple;

import org.ughklirn.loggerlogging.controller.Logger;
import org.ughklirn.loggerlogging.model.LogLevel;

@Deprecated
public final class SimpleLog {

  private SimpleLog() {}

  public static void init() { Logs.init(LogLevel.INFO); }

  public static void init(LogLevel rootLevel) { Logs.init(rootLevel); }

  public static void initFromProperties(String resourcePath) {
    Logs.initFromProperties(resourcePath);
  }

  public static Logger get(Class<?> type) { return Logs.get(type); }

  public static Logger get(String name) { return Logs.get(name); }

  public static Logger root() { return Logs.root(); }

  public static void shutdown() { Logs.shutdown(); }
}
