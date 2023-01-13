package org.ughklirn.loggerlogging.model;

public enum LogLevel {

  ALL(Integer.MIN_VALUE),
  TRACE(100),
  DEBUG(200),
  INFO(300),
  WARN(400),
  ERROR(500),
  FATAL(600),
  OFF(Integer.MAX_VALUE);

  private final int severity;

  LogLevel(int severity) { this.severity = severity; }

  public int getSeverity() { return severity; }

  public boolean isMoreSpecificThan(LogLevel other) {
    return this.severity >= other.severity;
  }

  public boolean isLessSpecificThan(LogLevel other) {
    return this.severity <= other.severity;
  }

  public static LogLevel forName(String name) { return forName(name, null); }

  public static LogLevel forName(String name, LogLevel defaultLevel) {
    if (name == null) {
      return defaultLevel;
    }
    String upper = name.trim().toUpperCase();
    for (LogLevel level : values()) {
      if (level.name().equals(upper)) {
        return level;
      }
    }
    return defaultLevel;
  }
}
