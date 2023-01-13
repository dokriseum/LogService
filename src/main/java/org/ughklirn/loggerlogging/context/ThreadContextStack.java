package org.ughklirn.loggerlogging.context;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class ThreadContextStack implements ContextStack {
  private static final InheritableThreadLocal<Deque<String>> localStack =
      new InheritableThreadLocal<Deque<String>>() {
        @Override
        protected Deque<String> childValue(Deque<String> parentValue) {
          return parentValue != null ? new ArrayDeque<>(parentValue) : null;
        }
      };

  @Override
  public void push(String message) {
    Deque<String> stack = localStack.get();
    if (stack == null) {
      stack = new ArrayDeque<>();
      localStack.set(stack);
    }
    stack.push(message);
  }

  @Override
  public String pop() {
    Deque<String> stack = localStack.get();
    if (stack == null || stack.isEmpty()) {
      return "";
    }
    String value = stack.pop();
    if (stack.isEmpty()) {
      localStack.remove();
    }
    return value;
  }

  @Override
  public String peek() {
    Deque<String> stack = localStack.get();
    if (stack == null || stack.isEmpty()) {
      return "";
    }
    return stack.peek();
  }

  @Override
  public void clear() {
    localStack.remove();
  }

  @Override
  public int getDepth() {
    Deque<String> stack = localStack.get();
    return stack != null ? stack.size() : 0;
  }

  @Override
  public List<String> asList() {
    Deque<String> stack = localStack.get();
    if (stack == null) {
      return new ArrayList<>();
    }
    // Return elements in insertion order (bottom to top).
    // ArrayDeque iteration order is head-to-tail (top to bottom for a stack),
    // so we collect into a list and reverse it to get insertion order.
    List<String> list = new ArrayList<>(stack);
    java.util.Collections.reverse(list);
    return list;
  }

  @Override
  public void trim(int depth) {
    if (depth < 0) {
      throw new IllegalArgumentException("Depth must not be negative");
    }
    Deque<String> stack = localStack.get();
    if (stack == null) {
      return;
    }
    while (stack.size() > depth) {
      stack.pop();
    }
    if (stack.isEmpty()) {
      localStack.remove();
    }
  }
}
