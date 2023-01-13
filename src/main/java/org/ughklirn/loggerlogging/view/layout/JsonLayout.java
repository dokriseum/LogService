package org.ughklirn.loggerlogging.view.layout;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import org.ughklirn.loggerlogging.model.LogEvent;
import org.ughklirn.loggerlogging.model.Message;
import org.ughklirn.loggerlogging.view.Layout;

public class JsonLayout implements Layout {

  private final Charset charset;

  public JsonLayout() { this(StandardCharsets.UTF_8); }

  public JsonLayout(Charset charset) {
    this.charset = charset != null ? charset : StandardCharsets.UTF_8;
  }

  @Override
  public byte[] toByteArray(LogEvent event) {
    return toSerializable(event).getBytes(charset);
  }

  @Override
  public String toSerializable(LogEvent event) {
    if (event == null) {
      return "{}";
    }

    StringBuilder sb = new StringBuilder(256);
    sb.append('{');
    appendField(sb, "timestamp",
                DateTimeFormatter.ISO_INSTANT.format(event.getInstant()));
    appendField(sb, "epochMillis", String.valueOf(event.getTimestamp()));
    appendField(sb, "level",
                event.getLevel() != null ? event.getLevel().name() : null);
    appendField(sb, "logger", event.getLoggerName());
    appendField(sb, "thread", event.getThreadName());

    Message message = event.getMessage();
    appendField(sb, "message",
                message != null ? message.getFormattedMessage() : null);

    if (event.getMarker() != null) {
      appendField(sb, "marker", event.getMarker().getName());
    }

    if (event.getThrown() != null) {
      appendField(sb, "throwable", event.getThrown().toString());
    }

    sb.append("\"mdc\":");
    appendMap(sb, event.getContextMap());
    sb.append(',');
    sb.append("\"ndc\":");
    appendArray(sb, event.getContextStack());

    sb.append('}');
    return sb.toString();
  }

  @Override
  public String getContentType() {
    return "application/json";
  }

  @Override
  public Map<String, String> getContentFormat() {
    Map<String, String> format = new LinkedHashMap<>();
    format.put("type", "json");
    format.put("charset", charset.name());
    return Collections.unmodifiableMap(format);
  }

  @Override
  public byte[] getHeader() {
    return null;
  }

  @Override
  public byte[] getFooter() {
    return null;
  }

  private static void appendField(StringBuilder sb, String key, String value) {
    sb.append('"').append(escape(key)).append('"').append(':');
    if (value == null) {
      sb.append("null");
    } else {
      sb.append('"').append(escape(value)).append('"');
    }
    sb.append(',');
  }

  private static void appendMap(StringBuilder sb, Map<String, String> map) {
    sb.append('{');
    if (map != null && !map.isEmpty()) {
      int index = 0;
      for (Map.Entry<String, String> entry : map.entrySet()) {
        if (index++ > 0) {
          sb.append(',');
        }
        sb.append('"').append(escape(entry.getKey())).append('"').append(':');
        if (entry.getValue() == null) {
          sb.append("null");
        } else {
          sb.append('"').append(escape(entry.getValue())).append('"');
        }
      }
    }
    sb.append('}');
  }

  private static void appendArray(StringBuilder sb,
                                  java.util.List<String> values) {
    sb.append('[');
    if (values != null && !values.isEmpty()) {
      for (int i = 0; i < values.size(); i++) {
        if (i > 0) {
          sb.append(',');
        }
        String value = values.get(i);
        if (value == null) {
          sb.append("null");
        } else {
          sb.append('"').append(escape(value)).append('"');
        }
      }
    }
    sb.append(']');
  }

  private static String escape(String value) {
    StringBuilder out = new StringBuilder(value.length() + 8);
    for (int i = 0; i < value.length(); i++) {
      char c = value.charAt(i);
      switch (c) {
      case '"':
        out.append("\\\"");
        break;
      case '\\':
        out.append("\\\\");
        break;
      case '\b':
        out.append("\\b");
        break;
      case '\f':
        out.append("\\f");
        break;
      case '\n':
        out.append("\\n");
        break;
      case '\r':
        out.append("\\r");
        break;
      case '\t':
        out.append("\\t");
        break;
      default:
        if (c < 0x20) {
          out.append(String.format("\\u%04x", (int)c));
        } else {
          out.append(c);
        }
      }
    }
    return out.toString();
  }
}
