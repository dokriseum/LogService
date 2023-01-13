package org.ughklirn.loggerlogging.model;

import java.time.Instant;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LogEvent {

  private final long timestamp;
  private final Instant instant;
  private final LogLevel level;
  private final Message message;
  private final String loggerName;
  private final String threadName;
  private final long threadId;
  private final Throwable thrown;
  private final Marker marker;
  private final Map<String, String> contextMap;
  private final List<String> contextStack;
  private final String loggerFqcn;
  private final StackTraceElement source;

  private LogEvent(Builder builder) {
    this.timestamp = builder.timestamp;
    this.instant = builder.instant;
    this.level = builder.level;
    this.message = builder.message;
    this.loggerName = builder.loggerName;
    this.threadName = builder.threadName;
    this.threadId = builder.threadId;
    this.thrown = builder.thrown;
    this.marker = builder.marker;
    this.contextMap =
        builder.contextMap != null
            ? Collections.unmodifiableMap(new HashMap<>(builder.contextMap))
            : Collections.emptyMap();
    this.contextStack = builder.contextStack != null
                            ? Collections.unmodifiableList(builder.contextStack)
                            : Collections.emptyList();
    this.loggerFqcn = builder.loggerFqcn;
    this.source = builder.source;
  }

  public static Builder builder() { return new Builder(); }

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

  @Override
  public String toString() {
    return "LogEvent{"
        + "timestamp=" + timestamp + ", level=" + level + ", loggerName='" +
        loggerName + '\'' + ", message=" +
        (message != null ? message.getFormattedMessage() : "null") +
        ", threadName='" + threadName + '\'' + '}';
  }

  public static class Builder {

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

    Builder() {}

    public Builder setTimestamp(long timestamp) {
      this.timestamp = timestamp;
      return this;
    }

    public Builder setInstant(Instant instant) {
      this.instant = instant;
      return this;
    }

    public Builder setLevel(LogLevel level) {
      this.level = level;
      return this;
    }

    public Builder setMessage(Message message) {
      this.message = message;
      return this;
    }

    public Builder setLoggerName(String loggerName) {
      this.loggerName = loggerName;
      return this;
    }

    public Builder setThreadName(String threadName) {
      this.threadName = threadName;
      return this;
    }

    public Builder setThreadId(long threadId) {
      this.threadId = threadId;
      return this;
    }

    public Builder setThrown(Throwable thrown) {
      this.thrown = thrown;
      return this;
    }

    public Builder setMarker(Marker marker) {
      this.marker = marker;
      return this;
    }

    public Builder setContextMap(Map<String, String> contextMap) {
      this.contextMap = contextMap;
      return this;
    }

    public Builder setContextStack(List<String> contextStack) {
      this.contextStack = contextStack;
      return this;
    }

    public Builder setLoggerFqcn(String loggerFqcn) {
      this.loggerFqcn = loggerFqcn;
      return this;
    }

    public Builder setSource(StackTraceElement source) {
      this.source = source;
      return this;
    }

    public LogEvent build() { return new LogEvent(this); }
  }
}
