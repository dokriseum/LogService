package org.ughklirn.loggerlogging.view.layout;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.ughklirn.loggerlogging.model.LogEvent;
import org.ughklirn.loggerlogging.view.Layout;
import org.ughklirn.loggerlogging.view.layout.pattern.PatternConverter;
import org.ughklirn.loggerlogging.view.layout.pattern.PatternParser;

public class PatternLayout implements Layout {

  public static final String DEFAULT_PATTERN = "%d [%t] %-5p %c - %m%n";

  private final String pattern;
  private final Charset charset;
  private final List<PatternConverter> converters;

  public PatternLayout() { this(DEFAULT_PATTERN); }

  public PatternLayout(String pattern) {
    this(pattern, StandardCharsets.UTF_8);
  }

  public PatternLayout(String pattern, Charset charset) {
    this.pattern =
        (pattern == null || pattern.isEmpty()) ? DEFAULT_PATTERN : pattern;
    this.charset = charset != null ? charset : StandardCharsets.UTF_8;
    this.converters = PatternParser.parse(this.pattern);
  }

  public String getPattern() { return pattern; }

  public Charset getCharset() { return charset; }

  @Override
  public byte[] toByteArray(LogEvent event) {
    return toSerializable(event).getBytes(charset);
  }

  @Override
  public String toSerializable(LogEvent event) {
    if (event == null) {
      return "";
    }

    StringBuilder buffer = new StringBuilder(128);
    for (PatternConverter converter : converters) {
      converter.format(event, buffer);
    }
    return buffer.toString();
  }

  @Override
  public String getContentType() {
    return "text/plain";
  }

  @Override
  public Map<String, String> getContentFormat() {
    Map<String, String> format = new LinkedHashMap<>();
    format.put("type", "pattern");
    format.put("pattern", pattern);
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
}
