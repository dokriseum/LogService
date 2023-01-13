package org.ughklirn.loggerlogging.web;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import org.ughklirn.loggerlogging.config.Setup;
import org.ughklirn.loggerlogging.controller.LogManager;
import org.ughklirn.loggerlogging.controller.Logger;
import org.ughklirn.loggerlogging.model.LogLevel;
import org.ughklirn.loggerlogging.model.config.ConfigurationSource;

@WebListener
public class WebLogListener implements ServletContextListener {

  private static final String CONFIG_PARAM = "loggerlogging.config";

  @Override
  public void contextInitialized(ServletContextEvent sce) {
    String configLocation =
        sce.getServletContext().getInitParameter(CONFIG_PARAM);

    if (configLocation != null && !configLocation.trim().isEmpty()) {
      Setup.properties(ConfigurationSource.fromResource(configLocation.trim()));
    } else {
      Setup.defaults(LogLevel.INFO);
    }

    Logger logger = LogManager.getLogger(WebLogListener.class);
    logger.info("LoggerLogging initialized for web application {}",
                sce.getServletContext().getContextPath());
  }

  @Override
  public void contextDestroyed(ServletContextEvent sce) {
    Logger logger = LogManager.getLogger(WebLogListener.class);
    logger.info("LoggerLogging shutdown for web application {}",
                sce.getServletContext().getContextPath());
    LogManager.shutdown();
  }
}
