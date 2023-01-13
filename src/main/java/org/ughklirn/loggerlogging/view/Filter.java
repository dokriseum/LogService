package org.ughklirn.loggerlogging.view;

import org.ughklirn.loggerlogging.model.LogEvent;
import org.ughklirn.loggerlogging.model.LogLevel;
import org.ughklirn.loggerlogging.model.Marker;
import org.ughklirn.loggerlogging.model.Message;

public interface Filter extends LifeCycle {

  FilterResult filter(LogEvent event);

  FilterResult filter(LogLevel level, Marker marker, Message message,
                      Throwable thrown);

  Filter getNext();

  void setNext(Filter next);
}
