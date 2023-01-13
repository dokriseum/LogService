package org.ughklirn.loggerlogging.context;

import java.util.List;

public final class NDC {
  private static final ContextStack contextStack = new ThreadContextStack();

  private NDC() {}

  public static void push(String message) { contextStack.push(message); }

  public static String pop() { return contextStack.pop(); }

  public static String peek() { return contextStack.peek(); }

  public static void clear() { contextStack.clear(); }

  public static int getDepth() { return contextStack.getDepth(); }

  public static List<String> asList() { return contextStack.asList(); }

  public static void trim(int depth) { contextStack.trim(depth); }

  public static CloseableContext pushCloseable(String message) {
    push(message);
    return new CloseableContext(CloseableContext.Type.NDC, null);
  }

  // Package-private access to the underlying ContextStack
  static ContextStack getContextStack() { return contextStack; }
}
