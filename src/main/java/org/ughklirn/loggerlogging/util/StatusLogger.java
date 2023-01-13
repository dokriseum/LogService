package org.ughklirn.loggerlogging.util;

import java.io.PrintStream;
import java.time.Instant;

public final class StatusLogger {

  public static final int TRACE = 100;

  public static final int DEBUG = 200;

  public static final int INFO = 300;

  public static final int WARN = 400;

  public static final int ERROR = 500;

  private static final StatusLogger INSTANCE = new StatusLogger();

  private volatile int level = INFO;

  private StatusLogger() {
    // singleton
  }

  public static StatusLogger getLogger() { return INSTANCE; }

  public void setLevel(final int level) { this.level = level; }

  public int getLevel() { return this.level; }

  public void trace(final String message) {
    log(TRACE, "TRACE", message, null);
  }

  public void debug(final String message) {
    log(DEBUG, "DEBUG", message, null);
  }

  public void info(final String message) { log(INFO, "INFO", message, null); }

  public void warn(final String message) { log(WARN, "WARN", message, null); }

  public void warn(final String message, final Throwable t) {
    log(WARN, "WARN", message, t);
  }

  public void error(final String message) {
    log(ERROR, "ERROR", message, null);
  }

  public void error(final String message, final Throwable t) {
    log(ERROR, "ERROR", message, t);
  }

  private void log(final int requestedLevel, final String levelName,
                   final String message, final Throwable t) {
    if (requestedLevel < this.level) {
      return;
    }
    final String timestamp = Instant.now().toString();
    final String threadName = Thread.currentThread().getName();
    final PrintStream err = System.err;
    err.println(timestamp + " " + levelName + " [" + threadName +
                "] StatusLogger " + message);
    if (t != null) {
      t.printStackTrace(err);
    }
  }
}
