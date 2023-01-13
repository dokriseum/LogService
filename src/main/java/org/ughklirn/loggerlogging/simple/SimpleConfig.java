package org.ughklirn.loggerlogging.simple;

import org.ughklirn.loggerlogging.model.LogLevel;
import org.ughklirn.loggerlogging.model.config.Configuration;
import org.ughklirn.loggerlogging.view.Appender;
import org.ughklirn.loggerlogging.view.Filter;

@Deprecated
public class SimpleConfig {

  private final LogConfig delegate = LogConfig.create();

  public static SimpleConfig create() { return new SimpleConfig(); }

  public SimpleConfig level(LogLevel level) {
    delegate.level(level);
    return this;
  }

  public SimpleConfig appender(Appender appender) {
    delegate.appender(appender);
    return this;
  }

  public SimpleConfig filter(Filter filter) {
    delegate.filter(filter);
    return this;
  }

  public SimpleConfig logger(String name, LogLevel level) {
    delegate.logger(name, level);
    return this;
  }

  public SimpleConfig logger(String name, LogLevel level, boolean additivity) {
    delegate.logger(name, level, additivity);
    return this;
  }

  public Configuration build() { return delegate.build(); }

  public Configuration apply() { return delegate.apply(); }
}
