package org.ughklirn.loggerlogging.view;

import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.ughklirn.loggerlogging.model.LogEvent;
import org.ughklirn.loggerlogging.view.appender.DefaultErrorHandler;
import org.ughklirn.loggerlogging.view.appender.ErrorHandler;

public abstract class AppenderBase implements Appender {

  private final String name;
  private volatile Layout layout;
  private volatile Filter filter;
  private volatile ErrorHandler errorHandler;
  private volatile LifeCycle.State state = State.INITIALIZED;
  private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
  private final boolean ignoreExceptions;

  protected AppenderBase(String name, Layout layout, Filter filter,
                         boolean ignoreExceptions) {
    this.name = name;
    this.layout = layout;
    this.filter = filter;
    this.ignoreExceptions = ignoreExceptions;
    this.errorHandler = new DefaultErrorHandler(this);
  }

  protected abstract void doAppend(LogEvent event);

  @Override
  public final void append(LogEvent event) {
    lock.readLock().lock();
    try {
      if (!isStarted()) {
        return;
      }
      if (filter != null) {
        FilterResult result = filter.filter(event);
        if (result == FilterResult.DENY) {
          return;
        }
      }
      try {
        doAppend(event);
      } catch (Exception e) {
        if (!ignoreExceptions) {
          throw e;
        }
        errorHandler.error("Error appending event", e);
      }
    } finally {
      lock.readLock().unlock();
    }
  }

  @Override
  public void start() {
    lock.writeLock().lock();
    try {
      state = State.STARTING;
      if (filter != null) {
        filter.start();
      }
      state = State.STARTED;
    } finally {
      lock.writeLock().unlock();
    }
  }

  @Override
  public void stop() {
    lock.writeLock().lock();
    try {
      state = State.STOPPING;
      if (filter != null) {
        filter.stop();
      }
      state = State.STOPPED;
    } finally {
      lock.writeLock().unlock();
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
  public State getState() {
    return state;
  }

  @Override
  public String getName() {
    return name;
  }

  @Override
  public Layout getLayout() {
    return layout;
  }

  @Override
  public void setLayout(Layout layout) {
    lock.writeLock().lock();
    try {
      this.layout = layout;
    } finally {
      lock.writeLock().unlock();
    }
  }

  @Override
  public Filter getFilter() {
    return filter;
  }

  @Override
  public void setFilter(Filter filter) {
    lock.writeLock().lock();
    try {
      this.filter = filter;
    } finally {
      lock.writeLock().unlock();
    }
  }

  @Override
  public boolean ignoreExceptions() {
    return ignoreExceptions;
  }

  @Override
  public ErrorHandler getErrorHandler() {
    return errorHandler;
  }

  @Override
  public void setErrorHandler(ErrorHandler handler) {
    lock.writeLock().lock();
    try {
      this.errorHandler = handler;
    } finally {
      lock.writeLock().unlock();
    }
  }
}
