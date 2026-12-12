package com.codivora.education.queue.service;

import com.codivora.education.queue.dto.ItemsRequest;
import com.codivora.education.queue.dto.OrderTraceResponse;
import com.codivora.education.queue.dto.TopKRequest;
import com.codivora.education.queue.dto.TopKResponse;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.PriorityQueue;
import org.springframework.stereotype.Service;

@Service
public class DequeAndHeapService {
  public OrderTraceResponse stack(ItemsRequest request) {
    List<String> items = requireItems(request);
    Deque<String> stack = new ArrayDeque<>();
    for (String item : items) {
      stack.push(item);
    }
    List<String> outputOrder = new ArrayList<>();
    while (!stack.isEmpty()) {
      outputOrder.add(stack.pop());
    }
    return new OrderTraceResponse(
        "ArrayDeque as a stack",
        items,
        outputOrder,
        "push adds to the head and pop removes from the head, so a stack is LIFO; ArrayDeque is "
            + "the modern replacement for the legacy synchronized Stack");
  }

  public OrderTraceResponse queue(ItemsRequest request) {
    List<String> items = requireItems(request);
    Deque<String> queue = new ArrayDeque<>();
    for (String item : items) {
      queue.offer(item);
    }
    List<String> outputOrder = new ArrayList<>();
    while (!queue.isEmpty()) {
      outputOrder.add(queue.poll());
    }
    return new OrderTraceResponse(
        "ArrayDeque as a queue",
        items,
        outputOrder,
        "offer adds to the tail and poll removes from the head, so a queue is FIFO; ArrayDeque is "
            + "a circular buffer with O(1) operations at both ends");
  }

  public TopKResponse topK(TopKRequest request) {
    if (request.values() == null || request.values().isEmpty()) {
      throw new IllegalArgumentException("values must not be empty");
    }
    if (request.k() < 1 || request.k() > request.values().size()) {
      throw new IllegalArgumentException("k must be between 1 and the number of values");
    }
    PriorityQueue<Integer> minHeap = new PriorityQueue<>();
    for (int value : request.values()) {
      minHeap.offer(value);
      if (minHeap.size() > request.k()) {
        minHeap.poll();
      }
    }
    List<Integer> heapIterationOrder = new ArrayList<>(minHeap);
    List<Integer> ascending = new ArrayList<>();
    while (!minHeap.isEmpty()) {
      ascending.add(minHeap.poll());
    }
    List<Integer> topK = new ArrayList<>(ascending);
    Collections.reverse(topK);
    return new TopKResponse(
        request.k(),
        topK,
        heapIterationOrder,
        ascending,
        "a size-k min-heap keeps the k largest values in O(n log k); iterating the heap returns "
            + "the raw array order which is NOT sorted, only the head is the minimum, so poll "
            + "repeatedly if you need order");
  }

  private static List<String> requireItems(ItemsRequest request) {
    if (request.items() == null || request.items().isEmpty()) {
      throw new IllegalArgumentException("items must not be empty");
    }
    return request.items();
  }
}
