package org.ughklirn.loggerlogging.util;

import java.util.Locale;

public final class Strings {

  private Strings() {
    // utility class
  }

  public static boolean isEmpty(final String str) {
    return str == null || str.isEmpty();
  }

  public static boolean isNotEmpty(final String str) { return !isEmpty(str); }

  public static boolean isBlank(final String str) {
    if (isEmpty(str)) {
      return true;
    }
    for (int i = 0; i < str.length(); i++) {
      if (!Character.isWhitespace(str.charAt(i))) {
        return false;
      }
    }
    return true;
  }

  public static String trimToNull(final String str) {
    if (str == null) {
      return null;
    }
    final String trimmed = str.trim();
    return trimmed.isEmpty() ? null : trimmed;
  }

  public static String toRootUpperCase(final String str) {
    if (str == null) {
      return null;
    }
    return str.toUpperCase(Locale.ROOT);
  }

  public static String toRootLowerCase(final String str) {
    if (str == null) {
      return null;
    }
    return str.toLowerCase(Locale.ROOT);
  }

  public static String repeat(final String str, final int count) {
    if (str == null) {
      return null;
    }
    if (count < 0) {
      throw new IllegalArgumentException("count must not be negative, was " +
                                         count);
    }
    if (count == 0 || str.isEmpty()) {
      return "";
    }
    if (count == 1) {
      return str;
    }
    final StringBuilder sb = new StringBuilder(str.length() * count);
    for (int i = 0; i < count; i++) {
      sb.append(str);
    }
    return sb.toString();
  }

  public static String leftPad(final String str, final int size,
                               final char padChar) {
    if (str == null) {
      return null;
    }
    final int padCount = size - str.length();
    if (padCount <= 0) {
      return str;
    }
    final StringBuilder sb = new StringBuilder(size);
    for (int i = 0; i < padCount; i++) {
      sb.append(padChar);
    }
    sb.append(str);
    return sb.toString();
  }

  public static String rightPad(final String str, final int size,
                                final char padChar) {
    if (str == null) {
      return null;
    }
    final int padCount = size - str.length();
    if (padCount <= 0) {
      return str;
    }
    final StringBuilder sb = new StringBuilder(size);
    sb.append(str);
    for (int i = 0; i < padCount; i++) {
      sb.append(padChar);
    }
    return sb.toString();
  }

  public static String truncate(final String str, final int maxLength) {
    if (maxLength < 0) {
      throw new IllegalArgumentException(
          "maxLength must not be negative, was " + maxLength);
    }
    if (str == null) {
      return null;
    }
    if (str.length() <= maxLength) {
      return str;
    }
    return str.substring(0, maxLength);
  }
}
