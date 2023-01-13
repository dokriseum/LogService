package org.ughklirn.loggerlogging.util;

public class ConfigurationException extends LoggerLoggingException {

  private static final long serialVersionUID = 1L;

  public ConfigurationException(final String message) { super(message); }

  public ConfigurationException(final String message, final Throwable cause) {
    super(message, cause);
  }

  public ConfigurationException(final Throwable cause) { super(cause); }
}
