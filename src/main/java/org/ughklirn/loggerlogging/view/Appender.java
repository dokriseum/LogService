package org.ughklirn.loggerlogging.view;

import org.ughklirn.loggerlogging.model.LogEvent;
import org.ughklirn.loggerlogging.view.appender.ErrorHandler;

public interface Appender extends LifeCycle {

  String getName();

  Layout getLayout();

  void setLayout(Layout layout);

  Filter getFilter();

  void setFilter(Filter filter);

  void append(LogEvent event);

  boolean ignoreExceptions();

  ErrorHandler getErrorHandler();

  void setErrorHandler(ErrorHandler handler);
}
