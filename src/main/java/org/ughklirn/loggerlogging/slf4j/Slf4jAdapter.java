package org.ughklirn.loggerlogging.slf4j;

public final class Slf4jAdapter {

  private Slf4jAdapter() {}

  public static org.slf4j.Logger logger(String name) {
    return Slf4jAdapterFactory.getLogger(name);
  }

  public static org.slf4j.Logger logger(Class<?> type) {
    return Slf4jAdapterFactory.getLogger(type);
  }
}
