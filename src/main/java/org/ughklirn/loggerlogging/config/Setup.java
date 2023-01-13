package org.ughklirn.loggerlogging.config;

import org.ughklirn.loggerlogging.controller.LogManager;
import org.ughklirn.loggerlogging.model.LogLevel;
import org.ughklirn.loggerlogging.model.config.Configuration;
import org.ughklirn.loggerlogging.model.config.ConfigurationSource;

public final class Setup {

  private Setup() {}

  public static Configuration defaults() { return defaults(LogLevel.INFO); }

  public static Configuration defaults(LogLevel rootLevel) {
    Configuration configuration = new ConfigBuilder().level(rootLevel).build();
    LogManager.configure(configuration);
    return configuration;
  }

  public static Configuration properties(ConfigurationSource source) {
    Configuration configuration = new PropertiesLoader().load(source);
    LogManager.configure(configuration);
    return configuration;
  }
}
