package org.ughklirn.loggerlogging.context;

import java.util.Map;

public final class MDC {
  private static final ContextMap contextMap = new ThreadContextMap();

  private MDC() {}

  public static void put(String key, String value) {
    contextMap.put(key, value);
  }

  public static String get(String key) { return contextMap.get(key); }

  public static void remove(String key) { contextMap.remove(key); }

  public static void clear() { contextMap.clear(); }

  public static boolean containsKey(String key) {
    return contextMap.containsKey(key);
  }

  public static Map<String, String> getCopyOfContextMap() {
    return contextMap.getCopy();
  }

  public static Map<String, String> getImmutableCopy() {
    return contextMap.getImmutableCopy();
  }

  public static boolean isEmpty() { return contextMap.isEmpty(); }

  public static CloseableContext putCloseable(String key, String value) {
    put(key, value);
    return new CloseableContext(CloseableContext.Type.MDC, key);
  }

  // Package-private access to the underlying ContextMap for
  // DefaultLogEventFactory
  static ContextMap getContextMap() { return contextMap; }
}
