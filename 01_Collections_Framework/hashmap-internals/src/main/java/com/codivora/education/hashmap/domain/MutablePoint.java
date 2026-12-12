package com.codivora.education.hashmap.domain;

import java.util.Objects;

public final class MutablePoint {
  private int x;
  private int y;

  public MutablePoint(int x, int y) {
    this.x = x;
    this.y = y;
  }

  public void moveTo(int newX, int newY) {
    this.x = newX;
    this.y = newY;
  }

  @Override
  public int hashCode() {
    return Objects.hash(x, y);
  }

  @Override
  public boolean equals(Object other) {
    return other instanceof MutablePoint point && point.x == x && point.y == y;
  }

  @Override
  public String toString() {
    return "(" + x + ", " + y + ")";
  }
}
