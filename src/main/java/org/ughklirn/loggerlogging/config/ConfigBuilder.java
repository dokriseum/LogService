package org.ughklirn.loggerlogging.config;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.ughklirn.loggerlogging.model.LogLevel;
import org.ughklirn.loggerlogging.model.config.DefaultConfiguration;
import org.ughklirn.loggerlogging.model.config.LoggerConfig;
import org.ughklirn.loggerlogging.view.Appender;
import org.ughklirn.loggerlogging.view.Filter;

public class ConfigBuilder {

  private LogLevel rootLevel = LogLevel.INFO;
  private Filter globalFilter;
  private final List<Appender> rootAppenders = new ArrayList<>();
  private final List<LoggerEntry> loggers = new ArrayList<>();

  public ConfigBuilder level(LogLevel rootLevel) {
    this.rootLevel = Objects.requireNonNull(rootLevel, "rootLevel");
    return this;
  }

  public ConfigBuilder filter(Filter filter) {
    this.globalFilter = filter;
    return this;
  }

  public ConfigBuilder appender(Appender appender) {
    if (appender != null) {
      rootAppenders.add(appender);
    }
    return this;
  }

  public ConfigBuilder logger(String name, LogLevel level) {
    return logger(name, level, true);
  }

  public ConfigBuilder logger(String name, LogLevel level, boolean additivity) {
    loggers.add(new LoggerEntry(name, level, additivity));
    return this;
  }

  public DefaultConfiguration build() {
    DefaultConfiguration configuration = new DefaultConfiguration();
    configuration.getRootLoggerConfig().setLevel(rootLevel);
    configuration.setFilter(globalFilter);

    for (Appender appender : rootAppenders) {
      configuration.addAppender(appender);
      configuration.getRootLoggerConfig().addAppender(appender);
    }

    for (LoggerEntry entry : loggers) {
      LoggerConfig loggerConfig = new LoggerConfig(entry.name, entry.level);
      loggerConfig.setAdditivity(entry.additivity);
      configuration.addLoggerConfig(entry.name, loggerConfig);
    }

    return configuration;
  }

  private static final class LoggerEntry {
    private final String name;
    private final LogLevel level;
    private final boolean additivity;

    private LoggerEntry(String name, LogLevel level, boolean additivity) {
      if (name == null || name.trim().isEmpty()) {
        throw new IllegalArgumentException("name must not be empty");
      }
      this.name = name.trim();
      this.level = level;
      this.additivity = additivity;
    }
  }
}
