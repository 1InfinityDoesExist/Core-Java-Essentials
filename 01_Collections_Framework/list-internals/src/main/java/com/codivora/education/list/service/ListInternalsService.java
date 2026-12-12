package com.codivora.education.list.service;

import com.codivora.education.list.domain.GrowableList;
import com.codivora.education.list.domain.NodeList;
import com.codivora.education.list.dto.AccessResponse;
import com.codivora.education.list.dto.GrowthResponse;
import com.codivora.education.list.dto.InsertCostResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;
import org.springframework.stereotype.Service;

@Service
public class ListInternalsService {
  public GrowthResponse arrayListGrowth(int additions) {
    if (additions < 0 || additions > 1_000_000) {
      throw new IllegalArgumentException("additions must be between 0 and 1000000");
    }
    GrowableList<Integer> list = new GrowableList<>();
    List<Integer> capacitySequence = new ArrayList<>();
    int previousCapacity = -1;
    for (int i = 0; i < additions; i++) {
      list.add(i);
      if (list.capacity() != previousCapacity) {
        capacitySequence.add(list.capacity());
        previousCapacity = list.capacity();
      }
    }
    return new GrowthResponse(
        additions,
        list.size(),
        list.capacity(),
        list.growthCount(),
        capacitySequence,
        "capacity grows old + (old >> 1) which is x1.5; each grow copies the whole array, "
            + "so appends are amortized O(1); pass the size to the constructor to skip the copies");
  }

  public InsertCostResponse insertCost(int size, int index) {
    if (size < 0 || size > 1_000_000) {
      throw new IllegalArgumentException("size must be between 0 and 1000000");
    }
    if (index < 0 || index > size) {
      throw new IllegalArgumentException("index must be between 0 and size");
    }
    GrowableList<Integer> list = new GrowableList<>(size + 1);
    IntStream.range(0, size).forEach(list::add);
    int shifted = list.add(index, -1);
    String complexity = shifted == 0 ? "O(1) tail append" : "O(n) middle insert";
    return new InsertCostResponse(
        size,
        index,
        shifted,
        complexity,
        "add(index, e) slides every later element one slot right with System.arraycopy; "
            + "index 0 shifts all "
            + size
            + " elements, index "
            + size
            + " shifts none");
  }

  public AccessResponse randomAccess(int size, int index) {
    if (size <= 0 || size > 1_000_000) {
      throw new IllegalArgumentException("size must be between 1 and 1000000");
    }
    if (index < 0 || index >= size) {
      throw new IllegalArgumentException("index must be between 0 and size - 1");
    }
    NodeList<Integer> chain = new NodeList<>();
    IntStream.range(0, size).forEach(chain::addLast);
    int hops = chain.hopsToIndex(index);
    return new AccessResponse(
        size,
        index,
        1,
        hops,
        chain.walksFromTail(index),
        "ArrayList get(i) is one indexed array read O(1); LinkedList has no index, "
            + "so it walks node by node from the nearer end O(n)");
  }
}
