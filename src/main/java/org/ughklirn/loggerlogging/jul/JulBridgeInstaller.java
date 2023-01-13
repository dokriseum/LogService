package org.ughklirn.loggerlogging.jul;

import java.util.logging.Handler;

public final class JulBridgeInstaller {

  private JulBridgeInstaller() {}

  public static void install() {
    java.util.logging.Logger root =
        java.util.logging.LogManager.getLogManager().getLogger("");

    for (Handler existing : root.getHandlers()) {
      root.removeHandler(existing);
    }

    root.addHandler(new JulBridgeHandler());
  }

  public static void uninstall() {
    java.util.logging.Logger root =
        java.util.logging.LogManager.getLogManager().getLogger("");
    for (Handler existing : root.getHandlers()) {
      if (existing instanceof JulBridgeHandler) {
        root.removeHandler(existing);
      }
    }
  }
}
