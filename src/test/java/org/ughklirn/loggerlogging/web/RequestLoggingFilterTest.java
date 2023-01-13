package org.ughklirn.loggerlogging.web;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.ughklirn.loggerlogging.config.ConfigBuilder;
import org.ughklirn.loggerlogging.context.MDC;
import org.ughklirn.loggerlogging.controller.LogManager;
import org.ughklirn.loggerlogging.controller.LoggerContext;
import org.ughklirn.loggerlogging.model.DefaultLogEventFactory;
import org.ughklirn.loggerlogging.model.LogLevel;
import org.ughklirn.loggerlogging.model.config.DefaultConfiguration;
import org.ughklirn.loggerlogging.view.appender.MemoryAppender;

class HttpLogFilterTest {

  @AfterEach
  void cleanup() {
    MDC.clear();
    LogManager.shutdown();
  }

  @Test
  void shouldLogRequestLifecycle() throws Exception {
    DefaultConfiguration configuration =
        new ConfigBuilder().level(LogLevel.INFO).build();

    MemoryAppender memoryAppender = new MemoryAppender("memory", 100);
    configuration.addAppender(memoryAppender);
    configuration.getRootLoggerConfig().addAppender(memoryAppender);

    LoggerContext context =
        new LoggerContext(configuration, DefaultLogEventFactory.INSTANCE);
    LogManager.setContext(context);

    HttpLogFilter filter = new HttpLogFilter();
    filter.init(Mockito.mock(FilterConfig.class));

    HttpServletRequest request = Mockito.mock(HttpServletRequest.class);
    HttpServletResponse response = Mockito.mock(HttpServletResponse.class);
    FilterChain chain = Mockito.mock(FilterChain.class);

    Mockito.when(request.getMethod()).thenReturn("GET");
    Mockito.when(request.getRequestURI()).thenReturn("/health");
    Mockito.when(request.getRemoteAddr()).thenReturn("127.0.0.1");
    Mockito.when(request.getHeader(HttpLogFilter.REQUEST_ID_HEADER))
        .thenReturn("req-1");

    Mockito
        .doAnswer(invocation -> {
          ServletRequest req = invocation.getArgument(0);
          ServletResponse res = invocation.getArgument(1);
          ((HttpServletResponse)res).setStatus(204);
          return null;
        })
        .when(chain)
        .doFilter(Mockito.any(ServletRequest.class),
                  Mockito.any(ServletResponse.class));

    filter.doFilter(request, response, chain);

    assertTrue(memoryAppender.getEvents().size() >= 2);
    String completion = memoryAppender.getEvents()
                            .get(memoryAppender.getEvents().size() - 1)
                            .getMessage()
                            .getFormattedMessage();
    assertTrue(completion.contains("status 204"));
    assertNull(MDC.get("request.id"));
    assertNull(MDC.get("response.status"));
    assertEquals(0, MDC.getCopyOfContextMap().size());
  }
}
