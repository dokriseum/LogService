package org.ughklirn.loggerlogging.jul;

public final class JulBridge {

  private JulBridge() {}

  public static void on() { JulBridgeInstaller.install(); }

  public static void off() { JulBridgeInstaller.uninstall(); }
}
