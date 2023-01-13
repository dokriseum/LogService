package org.ughklirn.loggerlogging.config;

import org.ughklirn.loggerlogging.model.LogLevel;
import org.ughklirn.loggerlogging.model.config.Configuration;
import org.ughklirn.loggerlogging.model.config.ConfigurationSource;

@Deprecated
public final class SimpleSetup {

  private SimpleSetup() {}

  public static Configuration defaults() {
    return Setup.defaults(LogLevel.INFO);
  }

  public static Configuration defaults(LogLevel rootLevel) {
    return Setup.defaults(rootLevel);
  }

  public static Configuration properties(ConfigurationSource source) {
    return Setup.properties(source);
  }
}
