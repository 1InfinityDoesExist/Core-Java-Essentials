package com.codivora.education.atomicity.domain;

public final class SynchronizedCounter {
  private long value;

  public synchronized void increment() {
    value++;
  }

  public synchronized long value() {
    return value;
  }
}
