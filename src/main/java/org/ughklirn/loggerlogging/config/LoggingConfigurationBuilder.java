package org.ughklirn.loggerlogging.config;

@Deprecated
public class LoggingConfigurationBuilder extends ConfigBuilder {

  public LoggingConfigurationBuilder
  rootLevel(org.ughklirn.loggerlogging.model.LogLevel rootLevel) {
    level(rootLevel);
    return this;
  }

  public LoggingConfigurationBuilder
  globalFilter(org.ughklirn.loggerlogging.view.Filter filter) {
    filter(filter);
    return this;
  }

  public LoggingConfigurationBuilder
  addRootAppender(org.ughklirn.loggerlogging.view.Appender appender) {
    appender(appender);
    return this;
  }

  public LoggingConfigurationBuilder
  addLogger(String name, org.ughklirn.loggerlogging.model.LogLevel level) {
    logger(name, level, true);
    return this;
  }

  public LoggingConfigurationBuilder
  addLogger(String name, org.ughklirn.loggerlogging.model.LogLevel level,
            boolean additivity) {
    logger(name, level, additivity);
    return this;
  }
}
