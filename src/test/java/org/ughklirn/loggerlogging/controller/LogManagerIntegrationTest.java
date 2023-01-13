package org.ughklirn.loggerlogging.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.ughklirn.loggerlogging.config.ConfigBuilder;
import org.ughklirn.loggerlogging.context.MDC;
import org.ughklirn.loggerlogging.context.NDC;
import org.ughklirn.loggerlogging.model.DefaultLogEventFactory;
import org.ughklirn.loggerlogging.model.LogEvent;
import org.ughklirn.loggerlogging.model.LogLevel;
import org.ughklirn.loggerlogging.model.config.DefaultConfiguration;
import org.ughklirn.loggerlogging.view.appender.MemoryAppender;

class LogManagerIntegrationTest {

  @AfterEach
  void cleanup() {
    MDC.clear();
    NDC.clear();
    LogManager.shutdown();
  }

  @Test
  void shouldLogMessageAndCaptureContext() {
    DefaultConfiguration configuration =
        new ConfigBuilder().level(LogLevel.TRACE).build();

    MemoryAppender memoryAppender = new MemoryAppender("memory", 100);
    configuration.addAppender(memoryAppender);
    configuration.getRootLoggerConfig().addAppender(memoryAppender);

    LoggerContext context =
        new LoggerContext(configuration, DefaultLogEventFactory.INSTANCE);
    LogManager.setContext(context);

    MDC.put("request.id", "abc-123");
    NDC.push("order-42");

    Logger logger = LogManager.getLogger("app.service.OrderService");
    logger.info("Loaded order {}", 42);

    List<LogEvent> events = memoryAppender.getEvents();
    assertFalse(events.isEmpty());

    LogEvent event = events.get(0);
    assertEquals(LogLevel.INFO, event.getLevel());
    assertEquals("Loaded order 42", event.getMessage().getFormattedMessage());
    assertEquals("abc-123", event.getContextMap().get("request.id"));
    assertEquals("order-42", event.getContextStack().get(0));
    assertNotNull(event.getSource());
  }
}
