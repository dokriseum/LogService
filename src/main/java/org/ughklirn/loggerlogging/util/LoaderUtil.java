package org.ughklirn.loggerlogging.util;

import java.io.InputStream;
import java.net.URL;

public final class LoaderUtil {

  private LoaderUtil() {
    // utility class
  }

  public static ClassLoader getClassLoader() {
    ClassLoader cl = null;
    try {
      cl = Thread.currentThread().getContextClassLoader();
    } catch (final SecurityException ignored) {
      // insufficient permissions to access thread context class loader
    }
    if (cl == null) {
      cl = LoaderUtil.class.getClassLoader();
    }
    if (cl == null) {
      cl = ClassLoader.getSystemClassLoader();
    }
    return cl;
  }

  public static Class<?> loadClass(final String className)
      throws ClassNotFoundException {
    Assert.requireNonEmpty(className, "className");
    return getClassLoader().loadClass(className);
  }

  public static URL findResource(final String resource) {
    if (resource == null) {
      return null;
    }
    final ClassLoader cl = getClassLoader();
    return cl.getResource(resource);
  }

  public static InputStream findResourceAsStream(final String resource) {
    if (resource == null) {
      return null;
    }
    final ClassLoader cl = getClassLoader();
    return cl.getResourceAsStream(resource);
  }
}
