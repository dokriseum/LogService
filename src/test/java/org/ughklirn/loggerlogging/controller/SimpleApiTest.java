package org.ughklirn.loggerlogging.controller;

import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.ughklirn.loggerlogging.model.LogLevel;
import org.ughklirn.loggerlogging.simple.Logs;

class SimpleApiTest {

  @AfterEach
  void cleanUp() {
    LogManager.shutdown();
  }

  @Test
  void simpleApiShouldWork() {
    Logs.init(LogLevel.INFO);

    Logger logger = Logs.get(SimpleApiTest.class);
    logger.info("hello");

    assertFalse(logger.isDebugEnabled());
  }
}
