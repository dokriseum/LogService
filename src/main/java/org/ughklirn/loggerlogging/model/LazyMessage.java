package org.ughklirn.loggerlogging.model;

import java.util.function.Supplier;

public class LazyMessage implements Message {

  private final Supplier<String> supplier;

  public LazyMessage(Supplier<String> supplier) {
    if (supplier == null) {
      throw new IllegalArgumentException("supplier must not be null");
    }
    this.supplier = supplier;
  }

  @Override
  public String getFormattedMessage() {
    return supplier.get();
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
    return null;
  }

  @Override
  public String toString() {
    return getFormattedMessage();
  }
}
