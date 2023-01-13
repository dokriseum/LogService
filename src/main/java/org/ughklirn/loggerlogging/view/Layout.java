package org.ughklirn.loggerlogging.view;

import java.util.Map;
import org.ughklirn.loggerlogging.model.LogEvent;

public interface Layout {

  byte[] toByteArray(LogEvent event);

  String toSerializable(LogEvent event);

  String getContentType();

  Map<String, String> getContentFormat();

  byte[] getHeader();

  byte[] getFooter();
}
