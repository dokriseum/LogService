package org.ughklirn.loggerlogging.util;

public final class PropertiesUtil {

  private static final String PREFIX = "loggerlogging.";

  private PropertiesUtil() {
    // utility class
  }

  public static String getProperty(final String key) {
    return getProperty(key, null);
  }

  public static String getProperty(final String key,
                                   final String defaultValue) {
    if (key == null) {
      return defaultValue;
    }
    String value = getSystemProperty(key);
    if (value == null && !key.startsWith(PREFIX)) {
      value = getSystemProperty(PREFIX + key);
    }
    return value != null ? value : defaultValue;
  }

  public static int getIntProperty(final String key, final int defaultValue) {
    final String value = getProperty(key);
    if (value == null) {
      return defaultValue;
    }
    try {
      return Integer.parseInt(value.trim());
    } catch (final NumberFormatException e) {
      return defaultValue;
    }
  }

  public static long getLongProperty(final String key,
                                     final long defaultValue) {
    final String value = getProperty(key);
    if (value == null) {
      return defaultValue;
    }
    try {
      return Long.parseLong(value.trim());
    } catch (final NumberFormatException e) {
      return defaultValue;
    }
  }

  public static boolean getBooleanProperty(final String key,
                                           final boolean defaultValue) {
    final String value = getProperty(key);
    if (value == null) {
      return defaultValue;
    }
    return Boolean.parseBoolean(value.trim());
  }

  private static String getSystemProperty(final String key) {
    try {
      return System.getProperty(key);
    } catch (final SecurityException e) {
      return null;
    }
  }
}
