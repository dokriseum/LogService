package org.ughklirn.loggerlogging.context;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ThreadContextMap implements ContextMap {
  private static final InheritableThreadLocal<Map<String, String>> localMap =
      new InheritableThreadLocal<Map<String, String>>() {
        @Override
        protected Map<String, String> childValue(
            Map<String, String> parentValue) {
          return parentValue != null ? new HashMap<>(parentValue) : null;
        }
      };

  @Override
  public void put(String key, String value) {
    Map<String, String> map = localMap.get();
    if (map == null) {
      map = new HashMap<>();
      localMap.set(map);
    }
    map.put(key, value);
  }

  @Override
  public String get(String key) {
    Map<String, String> map = localMap.get();
    return map != null ? map.get(key) : null;
  }

  @Override
  public void remove(String key) {
    Map<String, String> map = localMap.get();
    if (map != null) {
      map.remove(key);
      if (map.isEmpty()) {
        localMap.remove();
      }
    }
  }

  @Override
  public void clear() {
    localMap.remove();
  }

  @Override
  public boolean containsKey(String key) {
    Map<String, String> map = localMap.get();
    return map != null && map.containsKey(key);
  }

  @Override
  public Map<String, String> getCopy() {
    Map<String, String> map = localMap.get();
    return map != null ? new HashMap<>(map) : new HashMap<>();
  }

  @Override
  public Map<String, String> getImmutableCopy() {
    Map<String, String> map = localMap.get();
    return map != null ? Collections.unmodifiableMap(new HashMap<>(map))
                       : Collections.emptyMap();
  }

  @Override
  public boolean isEmpty() {
    Map<String, String> map = localMap.get();
    return map == null || map.isEmpty();
  }
}
