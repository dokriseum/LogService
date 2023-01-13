package org.ughklirn.loggerlogging.model.config;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

public interface ConfigurationSource {

  InputStream getInputStream() throws IOException;

  URL getURL();

  String getLocation();

  static ConfigurationSource fromURL(URL url) {
    return new DefaultConfigurationSource(url, null);
  }

  static ConfigurationSource fromResource(String resource) {
    URL url =
        Thread.currentThread().getContextClassLoader().getResource(resource);
    return new DefaultConfigurationSource(url, resource);
  }
}
