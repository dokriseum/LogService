package org.ughklirn.loggerlogging.model.config;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.ughklirn.loggerlogging.model.LogEvent;
import org.ughklirn.loggerlogging.model.LogLevel;
import org.ughklirn.loggerlogging.view.Appender;
import org.ughklirn.loggerlogging.view.Filter;
import org.ughklirn.loggerlogging.view.FilterResult;

public class LoggerConfig {

  private final String name;
  private volatile LogLevel level;
  private final List<AppenderRef> appenderRefs;
  private final CopyOnWriteArrayList<Appender> appenders;
  private volatile Filter filter;
  private volatile boolean additivity;
  private volatile LoggerConfig parent;

  public LoggerConfig(String name, LogLevel level) {
    this(name, level, Collections.emptyList());
  }

  public LoggerConfig(String name, LogLevel level,
                      List<AppenderRef> appenderRefs) {
    this.name = name != null ? name : "";
    this.level = level;
    this.appenderRefs =
        appenderRefs != null
            ? Collections.unmodifiableList(new ArrayList<>(appenderRefs))
            : Collections.emptyList();
    this.appenders = new CopyOnWriteArrayList<>();
    this.additivity = true;
  }

  public LogLevel getEffectiveLevel() {
    LogLevel effectiveLevel = this.level;
    if (effectiveLevel != null) {
      return effectiveLevel;
    }
    LoggerConfig current = this.parent;
    while (current != null) {
      effectiveLevel = current.level;
      if (effectiveLevel != null) {
        return effectiveLevel;
      }
      current = current.parent;
    }
    // Should not happen if root always has a level, but fallback to ERROR
    return LogLevel.ERROR;
  }

  public void log(LogEvent event) {
    if (filter != null) {
      FilterResult result = filter.filter(event);
      if (result == FilterResult.DENY) {
        return;
      }
    }

    for (Appender appender : appenders) {
      appender.append(event);
    }

    if (additivity && parent != null) {
      parent.log(event);
    }
  }

  public void addAppender(Appender appender) {
    if (appender != null) {
      appenders.addIfAbsent(appender);
    }
  }

  public void removeAppender(String name) {
    if (name == null) {
      return;
    }
    appenders.removeIf(a -> name.equals(a.getName()));
  }

  public String getName() { return name; }

  public LogLevel getLevel() { return level; }

  public void setLevel(LogLevel level) { this.level = level; }

  public List<AppenderRef> getAppenderRefs() { return appenderRefs; }

  public List<Appender> getAppenders() {
    return Collections.unmodifiableList(appenders);
  }

  public Filter getFilter() { return filter; }

  public void setFilter(Filter filter) { this.filter = filter; }

  public boolean isAdditivity() { return additivity; }

  public void setAdditivity(boolean additivity) {
    this.additivity = additivity;
  }

  public LoggerConfig getParent() { return parent; }

  public void setParent(LoggerConfig parent) { this.parent = parent; }

  @Override
  public String toString() {
    return "LoggerConfig{name='" + name + "', level=" + level +
        ", additivity=" + additivity + '}';
  }
}
