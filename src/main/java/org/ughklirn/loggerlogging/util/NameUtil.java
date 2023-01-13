package org.ughklirn.loggerlogging.util;

public final class NameUtil {

  private NameUtil() {
    // utility class
  }

  public static String getParentName(final String name) {
    if (name == null) {
      return null;
    }
    final int lastDot = name.lastIndexOf('.');
    if (lastDot < 0) {
      return null;
    }
    return name.substring(0, lastDot);
  }

  public static String getShortName(final String name) {
    if (name == null) {
      return null;
    }
    final int lastDot = name.lastIndexOf('.');
    if (lastDot < 0) {
      return name;
    }
    return name.substring(lastDot + 1);
  }

  public static String abbreviate(final String name, final int targetLength) {
    if (name == null) {
      return null;
    }
    if (name.length() <= targetLength) {
      return name;
    }

    final String[] segments = name.split("\\.");
    if (segments.length <= 1) {
      return name;
    }

    // Start abbreviating from the leftmost package segment.
    // Never abbreviate the last segment (the class name).
    final boolean[] abbreviated = new boolean[segments.length];
    for (int i = 0; i < segments.length - 1; i++) {
      if (computeLength(segments, abbreviated) <= targetLength) {
        break;
      }
      if (segments[i].length() > 1) {
        abbreviated[i] = true;
      }
    }

    final StringBuilder sb = new StringBuilder();
    for (int i = 0; i < segments.length; i++) {
      if (i > 0) {
        sb.append('.');
      }
      if (abbreviated[i]) {
        sb.append(segments[i].charAt(0));
      } else {
        sb.append(segments[i]);
      }
    }
    return sb.toString();
  }

  private static int computeLength(final String[] segments,
                                   final boolean[] abbreviated) {
    int length = segments.length - 1; // dots between segments
    for (int i = 0; i < segments.length; i++) {
      length += abbreviated[i] ? 1 : segments[i].length();
    }
    return length;
  }
}
