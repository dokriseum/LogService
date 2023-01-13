package org.ughklirn.loggerlogging.model;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public final class MarkerFactory {

  private static final ConcurrentMap<String, Marker> MARKERS =
      new ConcurrentHashMap<>();

  private MarkerFactory() {
    // static utility class
  }

  public static Marker getMarker(String name) {
    if (name == null) {
      throw new IllegalArgumentException("Marker name must not be null");
    }
    return MARKERS.computeIfAbsent(name, MarkerImpl::new);
  }

  public static boolean exists(String name) {
    return MARKERS.containsKey(name);
  }

  public static void clear() { MARKERS.clear(); }
}
