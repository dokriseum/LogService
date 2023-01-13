package org.ughklirn.loggerlogging.view.filter;

import org.ughklirn.loggerlogging.model.LogEvent;
import org.ughklirn.loggerlogging.model.LogLevel;
import org.ughklirn.loggerlogging.model.Marker;
import org.ughklirn.loggerlogging.model.Message;
import org.ughklirn.loggerlogging.view.Filter;
import org.ughklirn.loggerlogging.view.FilterResult;
import org.ughklirn.loggerlogging.view.LifeCycle;

public abstract class AbstractFilter implements Filter {

  private volatile Filter next;
  private volatile State state = State.INITIALIZED;

  @Override
  public Filter getNext() {
    return next;
  }

  @Override
  public void setNext(Filter next) {
    this.next = next;
  }

  @Override
  public void start() {
    state = State.STARTED;
    if (next != null && !next.isStarted()) {
      next.start();
    }
  }

  @Override
  public void stop() {
    state = State.STOPPED;
    if (next != null && !next.isStopped()) {
      next.stop();
    }
  }

  @Override
  public boolean isStarted() {
    return state == State.STARTED;
  }

  @Override
  public boolean isStopped() {
    return state == State.STOPPED;
  }

  @Override
  public LifeCycle.State getState() {
    return state;
  }

  @Override
  public FilterResult filter(LogLevel level, Marker marker, Message message,
                             Throwable thrown) {
    return FilterResult.NEUTRAL;
  }

  @Override
  public FilterResult filter(LogEvent event) {
    if (event == null) {
      return FilterResult.DENY;
    }
    return filter(event.getLevel(), event.getMarker(), event.getMessage(),
                  event.getThrown());
  }

  protected final FilterResult chain(FilterResult result, LogEvent event) {
    if (result == FilterResult.NEUTRAL && next != null) {
      return next.filter(event);
    }
    return result;
  }

  protected final FilterResult chain(FilterResult result, LogLevel level,
                                     Marker marker, Message message,
                                     Throwable thrown) {
    if (result == FilterResult.NEUTRAL && next != null) {
      return next.filter(level, marker, message, thrown);
    }
    return result;
  }
}
