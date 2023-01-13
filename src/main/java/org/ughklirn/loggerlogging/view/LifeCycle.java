package org.ughklirn.loggerlogging.view;

public interface LifeCycle {

  void start();

  void stop();

  boolean isStarted();

  boolean isStopped();

  State getState();

  enum State { INITIALIZED, STARTING, STARTED, STOPPING, STOPPED }
}
