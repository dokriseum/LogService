package org.ughklirn.loggerlogging.model;

public interface Marker {

  String getName();

  Marker[] getParents();

  boolean hasParents();

  boolean isInstanceOf(Marker marker);

  boolean isInstanceOf(String name);

  Marker addParent(Marker parent);

  boolean remove(Marker parent);
}
