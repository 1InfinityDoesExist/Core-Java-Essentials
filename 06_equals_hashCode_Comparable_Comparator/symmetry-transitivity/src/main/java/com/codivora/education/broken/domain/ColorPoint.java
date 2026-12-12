package com.codivora.education.broken.domain;

public class ColorPoint extends Point {
  private final String color;

  public ColorPoint(int x, int y, String color) {
    super(x, y);
    this.color = color;
  }

  @Override
  public boolean equals(Object other) {
    if (!(other instanceof Point)) {
      return false;
    }
    if (!(other instanceof ColorPoint colorPoint)) {
      return other.equals(this);
    }
    return super.equals(other) && color.equals(colorPoint.color);
  }
}
