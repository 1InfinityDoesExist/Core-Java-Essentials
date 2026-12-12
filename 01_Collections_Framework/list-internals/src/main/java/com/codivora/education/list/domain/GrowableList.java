package com.codivora.education.list.domain;

import java.util.Arrays;

public final class GrowableList<E> {
  private static final int DEFAULT_CAPACITY = 10;
  private Object[] elements;
  private int size;
  private int growthCount;

  public GrowableList() {
    elements = new Object[0];
  }

  public GrowableList(int initialCapacity) {
    if (initialCapacity < 0) {
      throw new IllegalArgumentException("initialCapacity must not be negative");
    }
    elements = new Object[initialCapacity];
  }

  public void add(E element) {
    ensureCapacity(size + 1);
    elements[size++] = element;
  }

  public int add(int index, E element) {
    if (index < 0 || index > size) {
      throw new IndexOutOfBoundsException("index " + index + " out of bounds for size " + size);
    }
    ensureCapacity(size + 1);
    int shifted = size - index;
    System.arraycopy(elements, index, elements, index + 1, shifted);
    elements[index] = element;
    size++;
    return shifted;
  }

  @SuppressWarnings("unchecked")
  public E get(int index) {
    if (index < 0 || index >= size) {
      throw new IndexOutOfBoundsException("index " + index + " out of bounds for size " + size);
    }
    return (E) elements[index];
  }

  private void ensureCapacity(int minCapacity) {
    if (minCapacity <= elements.length) {
      return;
    }
    int oldCapacity = elements.length;
    int newCapacity = oldCapacity == 0 ? DEFAULT_CAPACITY : oldCapacity + (oldCapacity >> 1);
    if (newCapacity < minCapacity) {
      newCapacity = minCapacity;
    }
    elements = Arrays.copyOf(elements, newCapacity);
    growthCount++;
  }

  public int size() {
    return size;
  }

  public int capacity() {
    return elements.length;
  }

  public int growthCount() {
    return growthCount;
  }
}
