package org.ughklirn.loggerlogging.model.config;

import java.util.Objects;

public class Property {

  private final String name;
  private final String value;

  public Property(String name, String value) {
    this.name = Objects.requireNonNull(name, "name must not be null");
    this.value = Objects.requireNonNull(value, "value must not be null");
  }

  public String getName() { return name; }

  public String getValue() { return value; }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Property property = (Property)o;
    return name.equals(property.name) && value.equals(property.value);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, value);
  }

  @Override
  public String toString() {
    return name + "=" + value;
  }
}
