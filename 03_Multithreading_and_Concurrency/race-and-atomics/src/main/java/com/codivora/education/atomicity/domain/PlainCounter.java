package com.codivora.education.atomicity.domain;

public final class PlainCounter {
  private long value;

  public void increment() {
    value++;
  }

  public long value() {
    return value;
  }
}
