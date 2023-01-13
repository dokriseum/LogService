package org.ughklirn.loggerlogging.controller;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.ughklirn.loggerlogging.model.DefaultLogEventFactory;
import org.ughklirn.loggerlogging.model.LogEventFactory;
import org.ughklirn.loggerlogging.model.config.Configuration;
import org.ughklirn.loggerlogging.model.config.ConfigurationListener;
import org.ughklirn.loggerlogging.model.config.DefaultConfiguration;

public class LoggerContext {

  private final ConcurrentMap<String, Logger> loggers =
      new ConcurrentHashMap<>();
  private final List<ConfigurationListener> listeners =
      new CopyOnWriteArrayList<>();

  private volatile Configuration configuration;
  private volatile LogEventFactory eventFactory;

  public LoggerContext() {
    this(new DefaultConfiguration(), DefaultLogEventFactory.INSTANCE);
  }

  public LoggerContext(Configuration configuration,
                       LogEventFactory eventFactory) {
    this.configuration = Objects.requireNonNull(configuration, "configuration");
    this.eventFactory = Objects.requireNonNull(eventFactory, "eventFactory");
    this.configuration.start();
  }

  public Logger get(String name) { return getLogger(name); }

  public Logger getLogger(String name) {
    String loggerName =
        (name == null || name.isEmpty()) ? LogManager.ROOT_LOGGER_NAME : name;
    return loggers.computeIfAbsent(loggerName,
                                   key -> new DefaultLogger(key, this));
  }

  public Logger get(Class<?> type) { return getLogger(type); }

  public Logger getLogger(Class<?> type) {
    return getLogger(type != null ? type.getName()
                                  : LogManager.ROOT_LOGGER_NAME);
  }

  public Configuration getConfiguration() { return configuration; }

  public void setConfiguration(Configuration newConfiguration) {
    Objects.requireNonNull(newConfiguration, "newConfiguration");

    Configuration old = this.configuration;
    newConfiguration.start();
    this.configuration = newConfiguration;

    if (old != null) {
      old.stop();
    }

    for (ConfigurationListener listener : listeners) {
      listener.onConfigurationChanged(old, newConfiguration);
    }
  }

  public LogEventFactory getEventFactory() { return eventFactory; }

  public void setEventFactory(LogEventFactory eventFactory) {
    this.eventFactory = Objects.requireNonNull(eventFactory, "eventFactory");
  }

  public void addConfigurationListener(ConfigurationListener listener) {
    if (listener != null) {
      listeners.add(listener);
    }
  }

  public void removeConfigurationListener(ConfigurationListener listener) {
    listeners.remove(listener);
  }

  public List<ConfigurationListener> getConfigurationListeners() {
    return listeners;
  }

  public void shutdown() {
    Configuration old = this.configuration;
    if (old != null) {
      old.stop();
    }
    loggers.clear();
  }
}
