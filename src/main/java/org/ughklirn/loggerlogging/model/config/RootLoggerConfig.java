package org.ughklirn.loggerlogging.model.config;

import org.ughklirn.loggerlogging.model.LogLevel;

public class RootLoggerConfig extends LoggerConfig {

  public RootLoggerConfig(LogLevel level) {
    super("", level != null ? level : LogLevel.ERROR);
  }

  @Override
  public void setLevel(LogLevel level) {
    super.setLevel(level != null ? level : LogLevel.ERROR);
  }

  @Override
  public void setParent(LoggerConfig parent) {
    // root logger has no parent
  }

  @Override
  public String toString() {
    return "RootLoggerConfig{level=" + getLevel() + '}';
  }
}
