package org.ughklirn.loggerlogging.model.config;

import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.ughklirn.loggerlogging.model.LogLevel;
import org.ughklirn.loggerlogging.view.Appender;
import org.ughklirn.loggerlogging.view.Filter;
import org.ughklirn.loggerlogging.view.appender.ConsoleAppender;
import org.ughklirn.loggerlogging.view.layout.PatternLayout;

public class DefaultConfiguration implements Configuration {

  private static final String DEFAULT_NAME = "Default";

  // TODO: Default pattern for ConsoleAppender: "%d [%t] %-5p %c - %m%n"
  public static final String DEFAULT_PATTERN = "%d [%t] %-5p %c - %m%n";

  private final RootLoggerConfig rootLoggerConfig;
  private final ConcurrentMap<String, LoggerConfig> loggerConfigs;
  private final ConcurrentMap<String, Appender> appenders;
  private final Map<String, String> properties;
  private volatile Filter filter;
  private final ConfigurationSource configurationSource;
  private volatile boolean started;

  public DefaultConfiguration() { this(null); }

  public DefaultConfiguration(ConfigurationSource configurationSource) {
    this.rootLoggerConfig = new RootLoggerConfig(LogLevel.ERROR);
    this.loggerConfigs = new ConcurrentHashMap<>();
    this.loggerConfigs.put("", rootLoggerConfig);
    this.appenders = new ConcurrentHashMap<>();
    this.properties = new ConcurrentHashMap<>();
    this.configurationSource = configurationSource;
    this.started = false;
    this.filter = null;

    Appender consoleAppender =
        new ConsoleAppender("Console", new PatternLayout(DEFAULT_PATTERN));
    addAppender(consoleAppender);
    rootLoggerConfig.addAppender(consoleAppender);
  }

  @Override
  public String getName() {
    return DEFAULT_NAME;
  }

  @Override
  public LoggerConfig getLoggerConfig(String name) {
    if (name == null || name.isEmpty()) {
      return rootLoggerConfig;
    }
    // Walk the hierarchy: try "com.example.Foo", then "com.example", then
    // "com", then root
    String searchName = name;
    while (true) {
      LoggerConfig config = loggerConfigs.get(searchName);
      if (config != null) {
        return config;
      }
      int lastDot = searchName.lastIndexOf('.');
      if (lastDot < 0) {
        return rootLoggerConfig;
      }
      searchName = searchName.substring(0, lastDot);
    }
  }

  @Override
  public Map<String, LoggerConfig> getLoggerConfigs() {
    return Collections.unmodifiableMap(loggerConfigs);
  }

  @Override
  public LoggerConfig getRootLoggerConfig() {
    return rootLoggerConfig;
  }

  @Override
  public Map<String, Appender> getAppenders() {
    return Collections.unmodifiableMap(appenders);
  }

  @Override
  public Appender getAppender(String name) {
    return appenders.get(name);
  }

  @Override
  public void addAppender(Appender appender) {
    if (appender != null) {
      appenders.put(appender.getName(), appender);
    }
  }

  @Override
  public void addLoggerConfig(String name, LoggerConfig config) {
    if (config != null) {
      String loggerName = name != null ? name : "";
      if (loggerName.isEmpty()) {
        config.setParent(null);
      } else {
        config.setParent(resolveParent(loggerName));
      }
      loggerConfigs.put(loggerName, config);
    }
  }

  @Override
  public Map<String, String> getProperties() {
    return Collections.unmodifiableMap(properties);
  }

  @Override
  public Filter getFilter() {
    return filter;
  }

  public void setFilter(Filter filter) { this.filter = filter; }

  @Override
  public ConfigurationSource getConfigurationSource() {
    return configurationSource;
  }

  @Override
  public void start() {
    for (Appender appender : appenders.values()) {
      if (!appender.isStarted()) {
        appender.start();
      }
    }
    if (filter != null && !filter.isStarted()) {
      filter.start();
    }
    started = true;
  }

  @Override
  public void stop() {
    if (filter != null && !filter.isStopped()) {
      filter.stop();
    }
    for (Appender appender : appenders.values()) {
      if (!appender.isStopped()) {
        appender.stop();
      }
    }
    started = false;
  }

  @Override
  public boolean isStarted() {
    return started;
  }

  @Override
  public String toString() {
    return "DefaultConfiguration{name='" + DEFAULT_NAME +
        "', rootLevel=" + rootLoggerConfig.getLevel() + '}';
  }

  private LoggerConfig resolveParent(String name) {
    int separator = name.lastIndexOf('.');
    while (separator > 0) {
      String parentName = name.substring(0, separator);
      LoggerConfig parent = loggerConfigs.get(parentName);
      if (parent != null) {
        return parent;
      }
      separator = parentName.lastIndexOf('.');
    }
    return rootLoggerConfig;
  }
}
