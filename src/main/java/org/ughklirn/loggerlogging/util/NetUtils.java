package org.ughklirn.loggerlogging.util;

import java.net.InetAddress;
import java.net.UnknownHostException;

public final class NetUtils {

  private static volatile String cachedHostName;

  private NetUtils() {
    // utility class
  }

  public static String getLocalHostName() {
    if (cachedHostName != null) {
      return cachedHostName;
    }
    try {
      final String hostName = InetAddress.getLocalHost().getHostName();
      cachedHostName = hostName;
      return hostName;
    } catch (final UnknownHostException e) {
      return "localhost";
    }
  }

  public static InetAddress getLocalAddress() {
    try {
      return InetAddress.getLocalHost();
    } catch (final UnknownHostException e) {
      return InetAddress.getLoopbackAddress();
    }
  }
}
