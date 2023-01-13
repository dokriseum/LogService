package org.ughklirn.loggerlogging.model;

public interface Message {

  String getFormattedMessage();

  Object[] getParameters();

  Throwable getThrowable();

  String getFormat();
}
