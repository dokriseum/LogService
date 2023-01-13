package org.ughklirn.loggerlogging.model;

public class FormattedMessage implements Message {

  private final String format;
  private final Object[] arguments;
  private transient String formattedMessage;

  public FormattedMessage(String format, Object... arguments) {
    this.format = format;
    this.arguments = arguments;
  }

  @Override
  public String getFormattedMessage() {
    if (formattedMessage == null) {
      formattedMessage = formatMessage();
    }
    return formattedMessage;
  }

  private String formatMessage() {
    if (format == null) {
      return null;
    }
    if (arguments == null || arguments.length == 0) {
      return format;
    }
    try {
      return String.format(format, arguments);
    } catch (Exception e) {
      return format;
    }
  }

  @Override
  public Object[] getParameters() {
    return arguments;
  }

  @Override
  public Throwable getThrowable() {
    if (arguments == null || arguments.length == 0) {
      return null;
    }
    Object last = arguments[arguments.length - 1];
    return (last instanceof Throwable) ? (Throwable)last : null;
  }

  @Override
  public String getFormat() {
    return format;
  }

  @Override
  public String toString() {
    return getFormattedMessage();
  }
}
