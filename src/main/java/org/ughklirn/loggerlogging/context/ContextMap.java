package org.ughklirn.loggerlogging.context;

import java.util.Map;

public interface ContextMap {
  void put(String key, String value);
  String get(String key);
  void remove(String key);
  void clear();
  boolean containsKey(String key);
  Map<String, String> getCopy();
  Map<String, String> getImmutableCopy();
  boolean isEmpty();
}
