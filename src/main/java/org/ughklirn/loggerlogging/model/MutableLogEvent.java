package org.ughklirn.loggerlogging.model;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MutableLogEvent {

  private long timestamp;
  private Instant instant;
  private LogLevel level;
  private Message message;
  private String loggerName;
  private String threadName;
  private long threadId;
  private Throwable thrown;
  private Marker marker;
  private Map<String, String> contextMap;
  private List<String> contextStack;
  private String loggerFqcn;
  private StackTraceElement source;

  public MutableLogEvent() { clear(); }

  public void clear() {
    this.timestamp = 0L;
    this.instant = null;
    this.level = null;
    this.message = null;
    this.loggerName = null;
    this.threadName = null;
    this.threadId = 0L;
    this.thrown = null;
    this.marker = null;
    this.contextMap = Collections.emptyMap();
    this.contextStack = Collections.emptyList();
    this.loggerFqcn = null;
    this.source = null;
  }

  public void initFrom(LogEvent event) {
    if (event == null) {
      clear();
      return;
    }
    this.timestamp = event.getTimestamp();
    this.instant = event.getInstant();
    this.level = event.getLevel();
    this.message = event.getMessage();
    this.loggerName = event.getLoggerName();
    this.threadName = event.getThreadName();
    this.threadId = event.getThreadId();
    this.thrown = event.getThrown();
    this.marker = event.getMarker();
    this.contextMap = event.getContextMap() != null
                          ? new HashMap<>(event.getContextMap())
                          : Collections.emptyMap();
    this.contextStack = event.getContextStack() != null
                            ? new ArrayList<>(event.getContextStack())
                            : Collections.emptyList();
    this.loggerFqcn = event.getLoggerFqcn();
    this.source = event.getSource();
  }

  public LogEvent toImmutable() {
    return LogEvent.builder()
        .setTimestamp(timestamp)
        .setInstant(instant)
        .setLevel(level)
        .setMessage(message)
        .setLoggerName(loggerName)
        .setThreadName(threadName)
        .setThreadId(threadId)
        .setThrown(thrown)
        .setMarker(marker)
        .setContextMap(contextMap)
        .setContextStack(contextStack)
        .setLoggerFqcn(loggerFqcn)
        .setSource(source)
        .build();
  }

  // --- Getters ---

  public long getTimestamp() { return timestamp; }

  public Instant getInstant() { return instant; }

  public LogLevel getLevel() { return level; }

  public Message getMessage() { return message; }

  public String getLoggerName() { return loggerName; }

  public String getThreadName() { return threadName; }

  public long getThreadId() { return threadId; }

  public Throwable getThrown() { return thrown; }

  public Marker getMarker() { return marker; }

  public Map<String, String> getContextMap() { return contextMap; }

  public List<String> getContextStack() { return contextStack; }

  public String getLoggerFqcn() { return loggerFqcn; }

  public StackTraceElement getSource() { return source; }

  // --- Setters ---

  public void setTimestamp(long timestamp) { this.timestamp = timestamp; }

  public void setInstant(Instant instant) { this.instant = instant; }

  public void setLevel(LogLevel level) { this.level = level; }

  public void setMessage(Message message) { this.message = message; }

  public void setLoggerName(String loggerName) { this.loggerName = loggerName; }

  public void setThreadName(String threadName) { this.threadName = threadName; }

  public void setThreadId(long threadId) { this.threadId = threadId; }

  public void setThrown(Throwable thrown) { this.thrown = thrown; }

  public void setMarker(Marker marker) { this.marker = marker; }

  public void setContextMap(Map<String, String> contextMap) {
    this.contextMap = contextMap != null ? contextMap : Collections.emptyMap();
  }

  public void setContextStack(List<String> contextStack) {
    this.contextStack =
        contextStack != null ? contextStack : Collections.emptyList();
  }

  public void setLoggerFqcn(String loggerFqcn) { this.loggerFqcn = loggerFqcn; }

  public void setSource(StackTraceElement source) { this.source = source; }

  @Override
  public String toString() {
    return "MutableLogEvent{"
        + "timestamp=" + timestamp + ", level=" + level + ", loggerName='" +
        loggerName + '\'' + ", message=" +
        (message != null ? message.getFormattedMessage() : "null") +
        ", threadName='" + threadName + '\'' + '}';
  }
}
