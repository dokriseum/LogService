package org.ughklirn.loggerlogging.model;

public class SimpleMessage implements Message {

  private final String message;

  public SimpleMessage(String message) { this.message = message; }

  @Override
  public String getFormattedMessage() {
    return message;
  }

  @Override
  public Object[] getParameters() {
    return null;
  }

  @Override
  public Throwable getThrowable() {
    return null;
  }

  @Override
  public String getFormat() {
    return message;
  }

  @Override
  public String toString() {
    return message;
  }
}
