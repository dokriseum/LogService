package org.ughklirn.loggerlogging.util;

public final class Assert {

  private Assert() {
    // utility class
  }

  public static <T> T requireNonNull(final T obj, final String name) {
    if (obj == null) {
      throw new NullPointerException(name + " must not be null");
    }
    return obj;
  }

  public static String requireNonEmpty(final String str, final String name) {
    requireNonNull(str, name);
    if (str.isEmpty()) {
      throw new IllegalArgumentException(name + " must not be empty");
    }
    return str;
  }

  public static int requirePositive(final int value, final String name) {
    if (value <= 0) {
      throw new IllegalArgumentException(name + " must be positive, was " +
                                         value);
    }
    return value;
  }
}
