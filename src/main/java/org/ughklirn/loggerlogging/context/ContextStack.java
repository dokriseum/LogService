package org.ughklirn.loggerlogging.context;

import java.util.List;

public interface ContextStack {
  void push(String message);
  String pop();
  String peek();
  void clear();
  int getDepth();
  List<String> asList();
  void trim(int depth);
}
