package org.ughklirn.loggerlogging.util;

public class LoggerLoggingException extends RuntimeException {

  private static final long serialVersionUID = 1L;

  public LoggerLoggingException(final String message) { super(message); }

  public LoggerLoggingException(final String message, final Throwable cause) {
    super(message, cause);
  }

  public LoggerLoggingException(final Throwable cause) { super(cause); }
}
