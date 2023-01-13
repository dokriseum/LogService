package org.ughklirn.loggerlogging.model;

import java.util.concurrent.CopyOnWriteArrayList;

class MarkerImpl implements Marker {

  private final String name;
  private final CopyOnWriteArrayList<Marker> parents;

  MarkerImpl(String name) {
    if (name == null) {
      throw new IllegalArgumentException("Marker name must not be null");
    }
    this.name = name;
    this.parents = new CopyOnWriteArrayList<>();
  }

  @Override
  public String getName() {
    return name;
  }

  @Override
  public Marker[] getParents() {
    return parents.toArray(new Marker[0]);
  }

  @Override
  public boolean hasParents() {
    return !parents.isEmpty();
  }

  @Override
  public boolean isInstanceOf(Marker marker) {
    if (marker == null) {
      return false;
    }
    return isInstanceOf(marker.getName());
  }

  @Override
  public boolean isInstanceOf(String name) {
    if (name == null) {
      return false;
    }
    if (this.name.equals(name)) {
      return true;
    }
    for (Marker parent : parents) {
      if (parent.isInstanceOf(name)) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Marker addParent(Marker parent) {
    if (parent == null) {
      throw new IllegalArgumentException("Parent marker must not be null");
    }
    if (!parents.contains(parent)) {
      parents.addIfAbsent(parent);
    }
    return this;
  }

  @Override
  public boolean remove(Marker parent) {
    return parents.remove(parent);
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof Marker)) {
      return false;
    }
    return name.equals(((Marker)o).getName());
  }

  @Override
  public int hashCode() {
    return name.hashCode();
  }

  @Override
  public String toString() {
    if (parents.isEmpty()) {
      return name;
    }
    StringBuilder sb = new StringBuilder(name);
    sb.append("[ ");
    boolean first = true;
    for (Marker parent : parents) {
      if (!first) {
        sb.append(", ");
      }
      sb.append(parent.getName());
      first = false;
    }
    sb.append(" ]");
    return sb.toString();
  }
}
