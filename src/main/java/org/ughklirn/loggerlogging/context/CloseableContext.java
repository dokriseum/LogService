package org.ughklirn.loggerlogging.context;

public class CloseableContext implements AutoCloseable {

  public enum Type { MDC, NDC }

  private final Type type;
  private final String key; // for MDC: the key to remove; for NDC: unused

  CloseableContext(Type type, String key) {
    this.type = type;
    this.key = key;
  }

  @Override
  public void close() {
    if (type == Type.MDC) {
      MDC.remove(key);
    } else {
      NDC.pop();
    }
  }
}
