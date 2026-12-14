package com.codivora.education.ordering.service;

import com.codivora.education.ordering.domain.LruCache;
import com.codivora.education.ordering.dto.LruOperation;
import com.codivora.education.ordering.dto.LruRequest;
import com.codivora.education.ordering.dto.LruResponse;
import com.codivora.education.ordering.dto.OrderResponse;
import com.codivora.education.ordering.dto.TreeNavigationResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.function.BiConsumer;
import java.util.stream.IntStream;
import org.springframework.stereotype.Service;

@Service
public class MapOrderingService {
  private static final Map<String, BiConsumer<LruCache<String, String>, LruOperation>>
      CACHE_OPERATIONS =
          Map.of(
              "put", (cache, operation) -> cache.put(operation.key(), operation.value()),
              "get", (cache, operation) -> cache.get(operation.key()));

  public LruResponse runLru(LruRequest request) {
    if (request.capacity() < 1 || request.capacity() > 10_000) {
      throw new IllegalArgumentException("capacity must be between 1 and 10000");
    }
    if (request.operations() == null) {
      throw new IllegalArgumentException("operations must not be null");
    }
    LruCache<String, String> cache = new LruCache<>(request.capacity());
    request
        .operations()
        .forEach(
            operation ->
                Optional.ofNullable(operation.type())
                    .map(String::toLowerCase)
                    .map(CACHE_OPERATIONS::get)
                    .orElseThrow(
                        () -> new IllegalArgumentException("operation type must be put or get"))
                    .accept(cache, operation));
    return new LruResponse(
        request.capacity(),
        new ArrayList<>(cache.keySet()),
        new ArrayList<>(cache.evicted()),
        "access-order LinkedHashMap iterates least-recently-used first; every get moves a key to "
            + "the tail, and removeEldestEntry evicts the head once size passes the capacity");
  }

  public OrderResponse insertionOrder(List<String> keys) {
    Map<String, Integer> linked = new LinkedHashMap<>();
    Map<String, Integer> hashed = new HashMap<>();
    IntStream.range(0, keys.size())
        .forEach(
            position -> {
              linked.put(keys.get(position), position);
              hashed.put(keys.get(position), position);
            });
    return new OrderResponse(
        new ArrayList<>(linked.keySet()),
        new ArrayList<>(hashed.keySet()),
        "LinkedHashMap threads a linked list through its entries so iteration matches insertion; "
            + "HashMap iteration order follows bucket layout and is not the insertion order");
  }

  public TreeNavigationResponse navigate(List<Integer> keys, int query) {
    if (keys == null || keys.isEmpty()) {
      throw new IllegalArgumentException("keys must not be empty");
    }
    TreeMap<Integer, String> schedule = new TreeMap<>();
    keys.forEach(key -> schedule.put(key, "meeting@" + key));
    return new TreeNavigationResponse(
        query,
        schedule.floorKey(query),
        schedule.ceilingKey(query),
        schedule.lowerKey(query),
        schedule.higherKey(query),
        schedule.firstKey(),
        schedule.lastKey(),
        new ArrayList<>(schedule.headMap(query).keySet()),
        new ArrayList<>(schedule.tailMap(query).keySet()),
        "TreeMap is a red-black tree kept in sorted order, so floor/ceiling/lower/higher and "
            + "headMap/tailMap ranges are O(log n); a HashMap would have to scan everything");
  }
}
