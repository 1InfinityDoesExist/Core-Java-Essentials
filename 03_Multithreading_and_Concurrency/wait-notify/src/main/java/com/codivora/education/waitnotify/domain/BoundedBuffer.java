package com.codivora.education.waitnotify.domain;

import java.util.ArrayDeque;
import java.util.Queue;

public final class BoundedBuffer<E> {
  private final Queue<E> queue = new ArrayDeque<>();
  private final int capacity;

  public BoundedBuffer(int capacity) {
    this.capacity = capacity;
  }

  public synchronized void put(E item) throws InterruptedException {
    while (queue.size() == capacity) {
      wait();
    }
    queue.add(item);
    notifyAll();
  }

  public synchronized E take() throws InterruptedException {
    while (queue.isEmpty()) {
      wait();
    }
    E item = queue.poll();
    notifyAll();
    return item;
  }
}
