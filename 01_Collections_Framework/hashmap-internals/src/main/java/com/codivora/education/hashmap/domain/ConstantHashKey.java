package com.codivora.education.hashmap.domain;

public final class ConstantHashKey {
  private final int id;

  public ConstantHashKey(int id) {
    this.id = id;
  }

  @Override
  public int hashCode() {
    return 1;
  }

  @Override
  public boolean equals(Object other) {
    return other instanceof ConstantHashKey key && key.id == id;
  }

  @Override
  public String toString() {
    return "key#" + id;
  }
}
