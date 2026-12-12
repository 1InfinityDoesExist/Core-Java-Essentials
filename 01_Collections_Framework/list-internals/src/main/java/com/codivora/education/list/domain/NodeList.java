package com.codivora.education.list.domain;

public final class NodeList<E> {
  private static final class Node<E> {
    private E item;
    private Node<E> prev;
    private Node<E> next;

    private Node(Node<E> prev, E item, Node<E> next) {
      this.prev = prev;
      this.item = item;
      this.next = next;
    }
  }

  private Node<E> first;
  private Node<E> last;
  private int size;

  public void addLast(E item) {
    Node<E> previousLast = last;
    Node<E> node = new Node<>(previousLast, item, null);
    last = node;
    if (previousLast == null) {
      first = node;
    } else {
      previousLast.next = node;
    }
    size++;
  }

  public void addFirst(E item) {
    Node<E> previousFirst = first;
    Node<E> node = new Node<>(null, item, previousFirst);
    first = node;
    if (previousFirst == null) {
      last = node;
    } else {
      previousFirst.prev = node;
    }
    size++;
  }

  public int hopsToIndex(int index) {
    if (index < 0 || index >= size) {
      throw new IndexOutOfBoundsException("index " + index + " out of bounds for size " + size);
    }
    int hops = 0;
    if (index < (size >> 1)) {
      Node<E> cursor = first;
      for (int i = 0; i < index; i++) {
        cursor = cursor.next;
        hops++;
      }
    } else {
      Node<E> cursor = last;
      for (int i = size - 1; i > index; i--) {
        cursor = cursor.prev;
        hops++;
      }
    }
    return hops;
  }

  public boolean walksFromTail(int index) {
    return index >= (size >> 1);
  }

  public int size() {
    return size;
  }
}
