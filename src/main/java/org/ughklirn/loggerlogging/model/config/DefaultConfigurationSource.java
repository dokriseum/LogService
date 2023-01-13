package org.ughklirn.loggerlogging.model.config;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

class DefaultConfigurationSource implements ConfigurationSource {

  private final URL url;
  private final String resource;

  DefaultConfigurationSource(URL url, String resource) {
    this.url = url;
    this.resource = resource;
  }

  @Override
  public InputStream getInputStream() throws IOException {
    if (url != null) {
      return url.openStream();
    }
    if (resource != null) {
      InputStream is =
          Thread.currentThread().getContextClassLoader().getResourceAsStream(
              resource);
      if (is == null) {
        throw new IOException("Resource not found: " + resource);
      }
      return is;
    }
    throw new IOException("No URL or resource configured for this source");
  }

  @Override
  public URL getURL() {
    return url;
  }

  @Override
  public String getLocation() {
    if (url != null) {
      return url.toString();
    }
    if (resource != null) {
      return resource;
    }
    return "unknown";
  }

  @Override
  public String toString() {
    return "ConfigurationSource{location=" + getLocation() + '}';
  }
}
