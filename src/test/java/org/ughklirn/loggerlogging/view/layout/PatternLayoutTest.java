package org.ughklirn.loggerlogging.view.layout;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Instant;
import org.junit.jupiter.api.Test;
import org.ughklirn.loggerlogging.model.LogEvent;
import org.ughklirn.loggerlogging.model.LogLevel;
import org.ughklirn.loggerlogging.model.SimpleMessage;

class PatternLayoutTest {

  @Test
  void shouldRenderPatternConverters() {
    PatternLayout layout = new PatternLayout("%p %c %m%n");

    LogEvent event = LogEvent.builder()
                         .setTimestamp(Instant.now().toEpochMilli())
                         .setInstant(Instant.now())
                         .setLevel(LogLevel.INFO)
                         .setLoggerName("com.example.App")
                         .setMessage(new SimpleMessage("Hello"))
                         .setThreadName("main")
                         .setThreadId(1)
                         .build();

    String rendered = layout.toSerializable(event);
    assertTrue(rendered.contains("INFO"));
    assertTrue(rendered.contains("com.example.App"));
    assertTrue(rendered.contains("Hello"));
  }
}
