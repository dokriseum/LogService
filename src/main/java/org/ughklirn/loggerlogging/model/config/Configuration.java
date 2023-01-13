package org.ughklirn.loggerlogging.model.config;

import java.util.Map;
import org.ughklirn.loggerlogging.view.Appender;
import org.ughklirn.loggerlogging.view.Filter;

public interface Configuration {

  String getName();

  LoggerConfig getLoggerConfig(String name);

  Map<String, LoggerConfig> getLoggerConfigs();

  LoggerConfig getRootLoggerConfig();

  Map<String, Appender> getAppenders();

  Appender getAppender(String name);

  void addAppender(Appender appender);

  void addLoggerConfig(String name, LoggerConfig config);

  Map<String, String> getProperties();

  Filter getFilter();

  ConfigurationSource getConfigurationSource();

  void start();

  void stop();

  boolean isStarted();
}
