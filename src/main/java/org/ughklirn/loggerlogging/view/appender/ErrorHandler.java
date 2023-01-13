package org.ughklirn.loggerlogging.view.appender;

import org.ughklirn.loggerlogging.model.LogEvent;

public interface ErrorHandler {

  void error(String message);

  void error(String message, Throwable throwable);

  void error(String message, LogEvent event, Throwable throwable);
}
