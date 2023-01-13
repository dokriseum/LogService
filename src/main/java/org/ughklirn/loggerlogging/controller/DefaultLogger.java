package org.ughklirn.loggerlogging.controller;

import java.util.Objects;
import org.ughklirn.loggerlogging.model.LogEvent;
import org.ughklirn.loggerlogging.model.LogLevel;
import org.ughklirn.loggerlogging.model.Marker;
import org.ughklirn.loggerlogging.model.Message;
import org.ughklirn.loggerlogging.model.SimpleMessage;
import org.ughklirn.loggerlogging.model.config.Configuration;
import org.ughklirn.loggerlogging.model.config.LoggerConfig;
import org.ughklirn.loggerlogging.view.Filter;
import org.ughklirn.loggerlogging.view.FilterResult;

final class DefaultLogger implements Logger {

  private static final String FQCN = DefaultLogger.class.getName();

  private final String name;
  private final LoggerContext context;

  DefaultLogger(String name, LoggerContext context) {
    this.name = name;
    this.context = context;
  }

  @Override
  public String getName() {
    return name;
  }

  @Override
  public boolean isEnabled(LogLevel level) {
    return isEnabled(level, null);
  }

  @Override
  public boolean isEnabled(LogLevel level, Marker marker) {
    if (level == null || level == LogLevel.OFF) {
      return false;
    }

    Configuration configuration = context.getConfiguration();
    LoggerConfig loggerConfig = configuration.getLoggerConfig(name);
    LogLevel effectiveLevel = loggerConfig.getEffectiveLevel();

    if (!level.isMoreSpecificThan(effectiveLevel)) {
      return false;
    }

    Filter globalFilter = configuration.getFilter();
    if (globalFilter != null) {
      FilterResult result = globalFilter.filter(level, marker, null, null);
      if (result == FilterResult.DENY) {
        return false;
      }
    }

    Filter loggerFilter = loggerConfig.getFilter();
    if (loggerFilter != null) {
      FilterResult result = loggerFilter.filter(level, marker, null, null);
      if (result == FilterResult.DENY) {
        return false;
      }
    }

    return true;
  }

  @Override
  public void log(LogLevel level, Message message) {
    log(level, null, message, null);
  }

  @Override
  public void log(LogLevel level, Message message, Throwable thrown) {
    log(level, null, message, thrown);
  }

  @Override
  public void log(LogLevel level, Marker marker, Message message,
                  Throwable thrown) {
    if (level == null || level == LogLevel.OFF) {
      return;
    }

    Message effectiveMessage =
        message != null ? message : new SimpleMessage(null);
    Throwable effectiveThrown =
        thrown != null ? thrown : effectiveMessage.getThrowable();

    if (!isEnabled(level, marker)) {
      return;
    }

    LogEvent event = context.getEventFactory().createEvent(
        name, marker, FQCN, level, effectiveMessage, effectiveThrown);

    Configuration configuration = context.getConfiguration();
    Filter globalFilter = configuration.getFilter();
    if (globalFilter != null &&
        globalFilter.filter(event) == FilterResult.DENY) {
      return;
    }

    LoggerConfig loggerConfig = configuration.getLoggerConfig(name);
    loggerConfig.log(event);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name);
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) {
      return true;
    }
    if (!(obj instanceof DefaultLogger)) {
      return false;
    }
    DefaultLogger other = (DefaultLogger)obj;
    return Objects.equals(this.name, other.name);
  }

  @Override
  public String toString() {
    return "Logger{"
        + "name='" + name + '\'' + '}';
  }
}
