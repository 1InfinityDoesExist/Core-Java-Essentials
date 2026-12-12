package com.codivora.education.iterator.service;

import com.codivora.education.iterator.dto.CmeResponse;
import com.codivora.education.iterator.dto.FixResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.stereotype.Service;

@Service
public class FailFastIteratorService {
  private static final String CANCELLED = "cancelled";

  public CmeResponse triggerConcurrentModification() {
    List<String> orders = sampleOrders();
    boolean threw = false;
    String exceptionType = null;
    try {
      for (String order : orders) {
        if (CANCELLED.equals(order)) {
          orders.remove(order);
        }
      }
    } catch (java.util.ConcurrentModificationException exception) {
      threw = true;
      exceptionType = exception.getClass().getName();
    }
    return new CmeResponse(
        threw,
        exceptionType,
        sampleOrders(),
        CANCELLED,
        "the enhanced-for loop uses a hidden fail-fast iterator; list.remove changes modCount "
            + "under it, so the next call to next() sees expectedModCount != modCount and throws");
  }

  public FixResponse fixWithIteratorRemove() {
    List<String> orders = sampleOrders();
    Iterator<String> iterator = orders.iterator();
    while (iterator.hasNext()) {
      if (CANCELLED.equals(iterator.next())) {
        iterator.remove();
      }
    }
    return new FixResponse(
        "Iterator.remove()",
        sampleOrders(),
        CANCELLED,
        orders,
        "the iterator's own remove keeps expectedModCount in sync with modCount, so iteration "
            + "continues safely");
  }

  public FixResponse fixWithRemoveIf() {
    List<String> orders = sampleOrders();
    orders.removeIf(CANCELLED::equals);
    return new FixResponse(
        "Collection.removeIf(predicate)",
        sampleOrders(),
        CANCELLED,
        orders,
        "removeIf does the whole filter in one bulk operation, so there is no half-finished "
            + "iteration to invalidate");
  }

  public FixResponse fixWithCopyOnWrite() {
    List<String> orders = new CopyOnWriteArrayList<>(sampleOrders());
    for (String order : orders) {
      if (CANCELLED.equals(order)) {
        orders.remove(order);
      }
    }
    return new FixResponse(
        "CopyOnWriteArrayList",
        sampleOrders(),
        CANCELLED,
        new ArrayList<>(orders),
        "CopyOnWriteArrayList iterates a snapshot taken when the iterator was created, so writes "
            + "never disturb it; ideal for read-mostly, concurrently-modified lists");
  }

  private static List<String> sampleOrders() {
    List<String> orders = new ArrayList<>();
    orders.add("active");
    orders.add("cancelled");
    orders.add("active");
    orders.add("shipped");
    orders.add("cancelled");
    orders.add("delivered");
    return orders;
  }
}
