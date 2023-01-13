package org.ughklirn.loggerlogging.simple;

import org.ughklirn.loggerlogging.config.ConfigBuilder;
import org.ughklirn.loggerlogging.controller.LogManager;
import org.ughklirn.loggerlogging.model.LogLevel;
import org.ughklirn.loggerlogging.model.config.Configuration;
import org.ughklirn.loggerlogging.view.Appender;
import org.ughklirn.loggerlogging.view.Filter;

public class LogConfig {

  private final ConfigBuilder builder = new ConfigBuilder();

  public static LogConfig create() { return new LogConfig(); }

  public LogConfig level(LogLevel level) {
    builder.level(level);
    return this;
  }

  public LogConfig appender(Appender appender) {
    builder.appender(appender);
    return this;
  }

  public LogConfig filter(Filter filter) {
    builder.filter(filter);
    return this;
  }

  public LogConfig logger(String name, LogLevel level) {
    builder.logger(name, level);
    return this;
  }

  public LogConfig logger(String name, LogLevel level, boolean additivity) {
    builder.logger(name, level, additivity);
    return this;
  }

  public Configuration build() { return builder.build(); }

  public Configuration apply() {
    Configuration configuration = build();
    LogManager.configure(configuration);
    return configuration;
  }
}
