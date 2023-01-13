package org.ughklirn.loggerlogging.model;

public class ParameterizedMessage implements Message {

  private static final String PLACEHOLDER = "{}";

  private final String pattern;
  private final Object[] parameters;
  private transient String formattedMessage;
  private transient Throwable throwable;

  public ParameterizedMessage(String pattern, Object... parameters) {
    this.pattern = pattern;
    this.parameters = parameters;
    extractThrowable();
  }

  private void extractThrowable() {
    if (parameters == null || parameters.length == 0) {
      return;
    }
    Object last = parameters[parameters.length - 1];
    if (last instanceof Throwable) {
      int placeholderCount = countPlaceholders(pattern);
      if (placeholderCount < parameters.length) {
        this.throwable = (Throwable)last;
      }
    }
  }

  private int countPlaceholders(String pattern) {
    if (pattern == null) {
      return 0;
    }
    int count = 0;
    int index = 0;
    while (true) {
      index = pattern.indexOf(PLACEHOLDER, index);
      if (index < 0) {
        break;
      }
      count++;
      index += PLACEHOLDER.length();
    }
    return count;
  }

  @Override
  public String getFormattedMessage() {
    if (formattedMessage == null) {
      formattedMessage = formatMessage();
    }
    return formattedMessage;
  }

  private String formatMessage() {
    if (pattern == null) {
      return null;
    }
    if (parameters == null || parameters.length == 0) {
      return pattern;
    }
    StringBuilder sb = new StringBuilder();
    int paramIndex = 0;
    int searchFrom = 0;
    int paramLimit =
        (throwable != null) ? parameters.length - 1 : parameters.length;

    while (searchFrom < pattern.length()) {
      int placeholderPos = pattern.indexOf(PLACEHOLDER, searchFrom);
      if (placeholderPos < 0 || paramIndex >= paramLimit) {
        sb.append(pattern, searchFrom, pattern.length());
        break;
      }
      sb.append(pattern, searchFrom, placeholderPos);
      sb.append(parameters[paramIndex] != null
                    ? parameters[paramIndex].toString()
                    : "null");
      paramIndex++;
      searchFrom = placeholderPos + PLACEHOLDER.length();
    }
    return sb.toString();
  }

  @Override
  public Object[] getParameters() {
    return parameters;
  }

  @Override
  public Throwable getThrowable() {
    return throwable;
  }

  @Override
  public String getFormat() {
    return pattern;
  }

  @Override
  public String toString() {
    return getFormattedMessage();
  }
}
