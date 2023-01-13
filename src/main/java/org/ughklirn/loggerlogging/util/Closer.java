package org.ughklirn.loggerlogging.util;

public final class Closer {

  private Closer() {
    // utility class
  }

  public static void closeSilently(final AutoCloseable closeable) {
    if (closeable != null) {
      try {
        closeable.close();
      } catch (final Exception ignored) {
        // silently swallow
      }
    }
  }

  public static void closeSilently(final AutoCloseable... closeables) {
    if (closeables != null) {
      for (final AutoCloseable closeable : closeables) {
        closeSilently(closeable);
      }
    }
  }
}
