package com.codivora.education.concurrent.service;

import com.codivora.education.concurrent.dto.LostUpdatesRequest;
import com.codivora.education.concurrent.dto.LostUpdatesResponse;
import com.codivora.education.concurrent.dto.NullKeyResponse;
import com.codivora.education.concurrent.dto.UnmodifiableResponse;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import org.springframework.stereotype.Service;

@Service
public class ConcurrentCollectionsService {
  private static final String KEY = "counter";

  public LostUpdatesResponse lostUpdates(LostUpdatesRequest request) {
    int threads = request.threads();
    int perThread = request.incrementsPerThread();
    if (threads < 1 || threads > 64) {
      throw new IllegalArgumentException("threads must be between 1 and 64");
    }
    if (perThread < 1 || perThread > 1_000_000) {
      throw new IllegalArgumentException("incrementsPerThread must be between 1 and 1000000");
    }
    Map<String, Integer> compound = new ConcurrentHashMap<>();
    compound.put(KEY, 0);
    runConcurrently(threads, perThread, () -> compound.put(KEY, compound.get(KEY) + 1));
    int compoundObserved = compound.get(KEY);

    Map<String, Integer> atomic = new ConcurrentHashMap<>();
    atomic.put(KEY, 0);
    runConcurrently(threads, perThread, () -> atomic.merge(KEY, 1, Integer::sum));
    int atomicObserved = atomic.get(KEY);

    int expected = threads * perThread;
    return new LostUpdatesResponse(
        threads,
        perThread,
        expected,
        compoundObserved,
        atomicObserved,
        expected - compoundObserved,
        "get-then-put is a check-then-act compound operation; another thread slips between the two "
            + "steps and updates are lost even on a thread-safe map; merge/compute do it atomically");
  }

  public NullKeyResponse nullKeys() {
    Map<String, String> hashMap = new HashMap<>();
    hashMap.put(null, "allowed");
    boolean hashMapAllows = hashMap.containsKey(null);
    String concurrentResult;
    try {
      Map<String, String> concurrent = new ConcurrentHashMap<>();
      concurrent.put(null, "rejected");
      concurrentResult = "no exception";
    } catch (NullPointerException exception) {
      concurrentResult = exception.getClass().getSimpleName();
    }
    return new NullKeyResponse(
        hashMapAllows,
        concurrentResult,
        "HashMap permits one null key; ConcurrentHashMap bans null keys and values because a null "
            + "return from get would be ambiguous under concurrency (absent vs mapped-to-null)");
  }

  public UnmodifiableResponse unmodifiable() {
    List<String> view = List.of("read", "only", "view");
    boolean threw = false;
    String exceptionType = null;
    try {
      view.add("mutate");
    } catch (UnsupportedOperationException exception) {
      threw = true;
      exceptionType = exception.getClass().getName();
    }
    return new UnmodifiableResponse(
        "add on an immutable List.of view",
        threw,
        exceptionType,
        view,
        "List.of and Collections.unmodifiableList return read-only views; any mutator throws "
            + "UnsupportedOperationException, which protects shared state from accidental writes");
  }

  private void runConcurrently(int threads, int perThread, Runnable action) {
    Thread[] workers = new Thread[threads];
    CountDownLatch start = new CountDownLatch(1);
    for (int i = 0; i < threads; i++) {
      workers[i] =
          new Thread(
              () -> {
                awaitStart(start);
                for (int j = 0; j < perThread; j++) {
                  action.run();
                }
              });
      workers[i].start();
    }
    start.countDown();
    for (Thread worker : workers) {
      joinQuietly(worker);
    }
  }

  private static void awaitStart(CountDownLatch start) {
    try {
      start.await();
    } catch (InterruptedException exception) {
      Thread.currentThread().interrupt();
      throw new IllegalStateException("worker interrupted before start", exception);
    }
  }

  private static void joinQuietly(Thread worker) {
    try {
      worker.join();
    } catch (InterruptedException exception) {
      Thread.currentThread().interrupt();
      throw new IllegalStateException("interrupted while joining workers", exception);
    }
  }
}
