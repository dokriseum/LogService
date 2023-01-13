package org.ughklirn.loggerlogging.config;

import org.ughklirn.loggerlogging.model.LogLevel;
import org.ughklirn.loggerlogging.model.config.Configuration;
import org.ughklirn.loggerlogging.model.config.ConfigurationSource;

@Deprecated
public final class LoggingConfigurator {

  private LoggingConfigurator() {}

  public static Configuration defaults(LogLevel rootLevel) {
    return Setup.defaults(rootLevel);
  }

  public static Configuration configureDefaults(LogLevel rootLevel) {
    return Setup.defaults(rootLevel);
  }

  public static Configuration properties(ConfigurationSource source) {
    return Setup.properties(source);
  }

  public static Configuration
  configureFromProperties(ConfigurationSource source) {
    return Setup.properties(source);
  }
}
