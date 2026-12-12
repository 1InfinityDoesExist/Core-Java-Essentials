package com.codivora.education.chooser.service;

import com.codivora.education.chooser.dto.CatalogResponse;
import com.codivora.education.chooser.dto.ChooserRequest;
import com.codivora.education.chooser.dto.ChooserResponse;
import com.codivora.education.chooser.dto.CollectionProfile;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CollectionChooserService {
  public ChooserResponse choose(ChooserRequest request) {
    String shape = normalize(request.shape());
    String ordering = normalize(request.ordering());
    return switch (shape) {
      case "map" -> chooseMap(ordering, request.threadSafe());
      case "set" -> chooseSet(ordering, request.threadSafe());
      case "list" -> chooseList(request.threadSafe(), normalize(request.accessPattern()));
      case "queue" -> chooseQueue(request.priority(), request.threadSafe());
      default -> throw new IllegalArgumentException("shape must be one of: list, set, map, queue");
    };
  }

  private ChooserResponse chooseMap(String ordering, boolean threadSafe) {
    if (threadSafe) {
      return new ChooserResponse(
          "ConcurrentHashMap",
          "O(1) average",
          "thread-safe key-value access with lock-free reads and per-bin locking on writes; "
              + "prefer it over Hashtable or Collections.synchronizedMap which take one whole-map lock");
    }
    return switch (ordering) {
      case "sorted" ->
          new ChooserResponse(
              "TreeMap",
              "O(log n)",
              "keys stay sorted in a red-black tree, giving floor/ceiling and range navigation");
      case "insertion" ->
          new ChooserResponse(
              "LinkedHashMap",
              "O(1) average",
              "hash speed plus predictable insertion-order iteration (access-order mode gives LRU)");
      default ->
          new ChooserResponse(
              "HashMap",
              "O(1) average",
              "fastest key-value lookup when iteration order does not matter");
    };
  }

  private ChooserResponse chooseSet(String ordering, boolean threadSafe) {
    if (threadSafe) {
      return new ChooserResponse(
          "ConcurrentHashMap.newKeySet()",
          "O(1) average",
          "a concurrent set backed by ConcurrentHashMap; use CopyOnWriteArraySet for read-mostly sets");
    }
    return switch (ordering) {
      case "sorted" ->
          new ChooserResponse(
              "TreeSet", "O(log n)", "unique elements kept sorted with range and nearest queries");
      case "insertion" ->
          new ChooserResponse(
              "LinkedHashSet", "O(1) average", "unique elements in insertion order");
      default ->
          new ChooserResponse("HashSet", "O(1) average", "unique elements, no ordering guarantee");
    };
  }

  private ChooserResponse chooseList(boolean threadSafe, String accessPattern) {
    if (threadSafe) {
      return new ChooserResponse(
          "CopyOnWriteArrayList",
          "O(1) read, O(n) write",
          "reads are lock-free on a stable snapshot; ideal for read-mostly lists such as listeners");
    }
    if ("ends".equals(accessPattern)) {
      return new ChooserResponse(
          "ArrayDeque",
          "O(1) at both ends",
          "a circular buffer that beats LinkedList for stack and queue usage");
    }
    return new ChooserResponse(
        "ArrayList",
        "O(1) random access",
        "one packed array with cache-friendly indexed reads; the default list unless you can name why not");
  }

  private ChooserResponse chooseQueue(boolean priority, boolean threadSafe) {
    if (priority) {
      return new ChooserResponse(
          "PriorityQueue",
          "O(log n) offer/poll",
          "a binary heap that always serves the smallest (or highest-priority) element next");
    }
    if (threadSafe) {
      return new ChooserResponse(
          "LinkedBlockingQueue",
          "O(1) offer/poll",
          "a bounded, blocking FIFO for producer-consumer handoff between threads");
    }
    return new ChooserResponse(
        "ArrayDeque",
        "O(1) offer/poll",
        "the fast single-threaded FIFO and LIFO, replacing the legacy Stack and LinkedList");
  }

  public CatalogResponse catalog() {
    List<CollectionProfile> collections =
        List.of(
            new CollectionProfile(
                "ArrayList", "List", "insertion", "O(1) index", "O(1) amortized end", "not safe"),
            new CollectionProfile(
                "LinkedList", "List/Deque", "insertion", "O(n) index", "O(1) ends", "not safe"),
            new CollectionProfile(
                "ArrayDeque", "Deque", "insertion", "n/a", "O(1) ends", "not safe"),
            new CollectionProfile(
                "HashMap", "Map", "none", "O(1) average", "O(1) average", "not safe"),
            new CollectionProfile(
                "LinkedHashMap",
                "Map",
                "insertion/access",
                "O(1) average",
                "O(1) average",
                "not safe"),
            new CollectionProfile("TreeMap", "Map", "sorted", "O(log n)", "O(log n)", "not safe"),
            new CollectionProfile(
                "HashSet", "Set", "none", "O(1) average", "O(1) average", "not safe"),
            new CollectionProfile("TreeSet", "Set", "sorted", "O(log n)", "O(log n)", "not safe"),
            new CollectionProfile(
                "PriorityQueue", "Queue", "heap-order", "O(1) peek", "O(log n)", "not safe"),
            new CollectionProfile(
                "ConcurrentHashMap", "Map", "none", "O(1) average", "O(1) average", "safe"),
            new CollectionProfile(
                "CopyOnWriteArrayList", "List", "insertion", "O(1) read", "O(n) write", "safe"));
    return new CatalogResponse(
        collections,
        "the whole rule in one line: Hash for speed, Linked for order, Tree for sorted, "
            + "ArrayDeque for ends, and the concurrent package for threads");
  }

  private static String normalize(String value) {
    return value == null ? "" : value.trim().toLowerCase();
  }
}
