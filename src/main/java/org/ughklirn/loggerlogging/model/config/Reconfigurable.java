package org.ughklirn.loggerlogging.model.config;

public interface Reconfigurable {

  Configuration reconfigure();

  long getWatchIntervalMillis();
}
