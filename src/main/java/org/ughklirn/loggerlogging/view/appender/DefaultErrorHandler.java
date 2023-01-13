package org.ughklirn.loggerlogging.view.appender;

import java.util.concurrent.atomic.AtomicLong;
import org.ughklirn.loggerlogging.model.LogEvent;
import org.ughklirn.loggerlogging.view.Appender;

public class DefaultErrorHandler implements ErrorHandler {

  private static final long RATE_LIMIT_MS = 5L * 60L * 1000L;

  private final Appender appender;
  private final AtomicLong lastErrorTime = new AtomicLong(0);

  public DefaultErrorHandler(Appender appender) { this.appender = appender; }

  @Override
  public void error(String message) {
    if (shouldReport()) {
      System.err.println("LoggerLogging error in appender [" +
                         appender.getName() + "]: " + message);
    }
  }

  @Override
  public void error(String message, Throwable throwable) {
    if (shouldReport()) {
      System.err.println("LoggerLogging error in appender [" +
                         appender.getName() + "]: " + message);
      if (throwable != null) {
        throwable.printStackTrace(System.err);
      }
    }
  }

  @Override
  public void error(String message, LogEvent event, Throwable throwable) {
    if (shouldReport()) {
      System.err.println("LoggerLogging error in appender [" +
                         appender.getName() + "]: " + message);
      if (throwable != null) {
        throwable.printStackTrace(System.err);
      }
    }
  }

  private boolean shouldReport() {
    long now = System.currentTimeMillis();
    long last = lastErrorTime.get();
    if (now - last >= RATE_LIMIT_MS) {
      return lastErrorTime.compareAndSet(last, now);
    }
    return false;
  }
}
