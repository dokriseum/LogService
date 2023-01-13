package org.ughklirn.loggerlogging.model.config;

public interface ConfigurationListener {

  void onConfigurationChanged(Configuration oldConfig, Configuration newConfig);
}
