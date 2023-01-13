package org.ughklirn.loggerlogging.model.config;

import java.util.Objects;
import org.ughklirn.loggerlogging.model.LogLevel;

public class AppenderRef {

  private final String ref;
  private final LogLevel level;

  public AppenderRef(String ref, LogLevel level) {
    this.ref = Objects.requireNonNull(ref, "ref must not be null");
    this.level = level;
  }

  public AppenderRef(String ref) { this(ref, null); }

  public String getRef() { return ref; }

  public LogLevel getLevel() { return level; }

  @Override
  public String toString() {
    return "AppenderRef{ref='" + ref + "', level=" + level + '}';
  }
}
