package org.ughklirn.loggerlogging.web;

import java.io.IOException;
import java.util.UUID;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpServletResponseWrapper;
import org.ughklirn.loggerlogging.context.MDC;
import org.ughklirn.loggerlogging.controller.LogManager;
import org.ughklirn.loggerlogging.controller.Logger;

public class HttpLogFilter implements Filter {

  public static final String REQUEST_ID_HEADER = "X-Request-Id";

  private Logger logger;

  @Override
  public void init(FilterConfig filterConfig) {
    this.logger = LogManager.getLogger(HttpLogFilter.class);
  }

  @Override
  public void doFilter(ServletRequest request, ServletResponse response,
                       FilterChain chain) throws IOException, ServletException {

    if (!(request instanceof HttpServletRequest) ||
        !(response instanceof HttpServletResponse)) {
      chain.doFilter(request, response);
      return;
    }

    HttpServletRequest httpRequest = (HttpServletRequest)request;
    ResponseWrapper httpResponse =
        new ResponseWrapper((HttpServletResponse)response);

    String requestId = getRequestId(httpRequest);
    long startNanos = System.nanoTime();

    MDC.put("request.id", requestId);
    MDC.put("request.method", httpRequest.getMethod());
    MDC.put("request.uri", httpRequest.getRequestURI());
    MDC.put("request.remote", request.getRemoteAddr());

    logger.info("HTTP {} {} started", httpRequest.getMethod(),
                httpRequest.getRequestURI());

    try {
      chain.doFilter(httpRequest, httpResponse);
    } finally {
      long durationMs = (System.nanoTime() - startNanos) / 1_000_000L;
      int statusCode = httpResponse.getStatus();
      MDC.put("response.status", String.valueOf(statusCode));
      MDC.put("request.durationMs", String.valueOf(durationMs));

      logger.info("HTTP {} {} completed with status {} in {} ms",
                  httpRequest.getMethod(), httpRequest.getRequestURI(),
                  statusCode, durationMs);

      MDC.remove("response.status");
      MDC.remove("request.durationMs");
      MDC.remove("request.id");
      MDC.remove("request.method");
      MDC.remove("request.uri");
      MDC.remove("request.remote");
    }
  }

  @Override
  public void destroy() {
    // no resources to release
  }

  private static String getRequestId(HttpServletRequest request) {
    String existing = request.getHeader(REQUEST_ID_HEADER);
    if (existing != null && !existing.trim().isEmpty()) {
      return existing.trim();
    }
    return UUID.randomUUID().toString();
  }

  private static final class ResponseWrapper
      extends HttpServletResponseWrapper {

    private int status = HttpServletResponse.SC_OK;

    private ResponseWrapper(HttpServletResponse response) { super(response); }

    @Override
    public void setStatus(int sc) {
      this.status = sc;
      super.setStatus(sc);
    }

    @Override
    public void sendError(int sc) throws IOException {
      this.status = sc;
      super.sendError(sc);
    }

    @Override
    public void sendError(int sc, String msg) throws IOException {
      this.status = sc;
      super.sendError(sc, msg);
    }

    @Override
    public void sendRedirect(String location) throws IOException {
      this.status = HttpServletResponse.SC_FOUND;
      super.sendRedirect(location);
    }

    @Override
    public int getStatus() {
      return status;
    }
  }
}
