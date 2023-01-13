package org.ughklirn.loggerlogging.model;

public class ObjectMessage implements Message {

  private final Object object;

  public ObjectMessage(Object object) { this.object = object; }

  @Override
  public String getFormattedMessage() {
    return object != null ? object.toString() : "null";
  }

  @Override
  public Object[] getParameters() {
    return new Object[] {object};
  }

  @Override
  public Throwable getThrowable() {
    return (object instanceof Throwable) ? (Throwable)object : null;
  }

  @Override
  public String getFormat() {
    return getFormattedMessage();
  }

  @Override
  public String toString() {
    return getFormattedMessage();
  }
}
