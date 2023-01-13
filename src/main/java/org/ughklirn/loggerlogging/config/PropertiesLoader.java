package org.ughklirn.loggerlogging.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import org.ughklirn.loggerlogging.model.LogLevel;
import org.ughklirn.loggerlogging.model.config.Configuration;
import org.ughklirn.loggerlogging.model.config.ConfigurationSource;
import org.ughklirn.loggerlogging.util.ConfigurationException;

public class PropertiesLoader {

  public Configuration load(ConfigurationSource source) {
    if (source == null) {
      throw new ConfigurationException("Configuration source must not be null");
    }

    Properties properties = new Properties();
    try (InputStream inputStream = source.getInputStream()) {
      properties.load(inputStream);
    } catch (IOException e) {
      throw new ConfigurationException(
          "Could not read configuration from " + source.getLocation(), e);
    }

    ConfigBuilder builder = new ConfigBuilder();
    LogLevel rootLevel =
        LogLevel.forName(properties.getProperty("root.level"), LogLevel.INFO);
    builder.level(rootLevel);

    for (String propertyName : properties.stringPropertyNames()) {
      if (!propertyName.startsWith("logger.") ||
          !propertyName.endsWith(".level")) {
        continue;
      }

      String loggerName = propertyName.substring(
          "logger.".length(), propertyName.length() - ".level".length());
      LogLevel loggerLevel =
          LogLevel.forName(properties.getProperty(propertyName), null);

      String additivityKey = "logger." + loggerName + ".additivity";
      boolean additivity =
          Boolean.parseBoolean(properties.getProperty(additivityKey, "true"));

      builder.logger(loggerName, loggerLevel, additivity);
    }

    return builder.build();
  }
}
