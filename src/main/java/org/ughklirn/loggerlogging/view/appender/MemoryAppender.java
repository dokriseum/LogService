package org.ughklirn.loggerlogging.view.appender;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.ughklirn.loggerlogging.model.LogEvent;
import org.ughklirn.loggerlogging.view.AppenderBase;
import org.ughklirn.loggerlogging.view.Filter;
import org.ughklirn.loggerlogging.view.Layout;

public class MemoryAppender extends AppenderBase {

  private final int maxSize;
  private final CopyOnWriteArrayList<LogEvent> events =
      new CopyOnWriteArrayList<>();

  public MemoryAppender(String name, int maxSize) {
    this(name, null, null, true, maxSize);
  }

  public MemoryAppender(String name, Layout layout, Filter filter,
                        boolean ignoreExceptions, int maxSize) {
    super(name, layout, filter, ignoreExceptions);
    if (maxSize <= 0) {
      throw new IllegalArgumentException("maxSize must be > 0");
    }
    this.maxSize = maxSize;
  }

  @Override
  protected void doAppend(LogEvent event) {
    if (events.size() >= maxSize) {
      events.remove(0);
    }
    events.add(event);
  }

  public List<LogEvent> getEvents() {
    return Collections.unmodifiableList(new ArrayList<>(events));
  }

  public void clear() { events.clear(); }
}
