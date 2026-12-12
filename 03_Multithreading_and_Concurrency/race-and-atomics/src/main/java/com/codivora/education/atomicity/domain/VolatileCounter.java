package com.codivora.education.atomicity.domain;

public final class VolatileCounter {
  private volatile long value;

  public void increment() {
    value++;
  }

  public long value() {
    return value;
  }
}
