package com.codivora.education.parallel.service;

import com.codivora.education.parallel.dto.OrderingResponse;
import com.codivora.education.parallel.dto.PrimeResponse;
import com.codivora.education.parallel.dto.UnsafeResponse;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;
import org.springframework.stereotype.Service;

@Service
public class ParallelStreamsService {
  public PrimeResponse primeCount(int limit) {
    if (limit < 2 || limit > 5_000_000) {
      throw new IllegalArgumentException("limit must be between 2 and 5000000");
    }
    long startSequential = System.nanoTime();
    long sequential = IntStream.rangeClosed(2, limit).filter(this::isPrime).count();
    long sequentialMillis = (System.nanoTime() - startSequential) / 1_000_000;

    long startParallel = System.nanoTime();
    long parallel = IntStream.rangeClosed(2, limit).parallel().filter(this::isPrime).count();
    long parallelMillis = (System.nanoTime() - startParallel) / 1_000_000;

    return new PrimeResponse(limit, sequential, parallel, sequentialMillis, parallelMillis);
  }

  public UnsafeResponse unsafeAccumulation(int limit) {
    if (limit < 1 || limit > 1_000_000) {
      throw new IllegalArgumentException("limit must be between 1 and 1000000");
    }
    AtomicInteger safe = new AtomicInteger();
    int[] racy = {0};
    IntStream.rangeClosed(1, limit)
        .parallel()
        .forEach(
            value -> {
              racy[0]++;
              safe.incrementAndGet();
            });
    return new UnsafeResponse(
        limit,
        racy[0],
        safe.get(),
        "racy[0]++ from many threads loses updates; AtomicInteger stays correct");
  }

  public OrderingResponse ordering() {
    List<Integer> unordered = Collections.synchronizedList(new java.util.ArrayList<>());
    IntStream.rangeClosed(1, 16).parallel().forEach(unordered::add);
    List<Integer> ordered = Collections.synchronizedList(new java.util.ArrayList<>());
    IntStream.rangeClosed(1, 16).parallel().forEachOrdered(ordered::add);
    return new OrderingResponse(unordered, ordered);
  }

  public long parallelSum(int limit) {
    if (limit < 1 || limit > 1_000_000) {
      throw new IllegalArgumentException("limit must be between 1 and 1000000");
    }
    return IntStream.rangeClosed(1, limit).parallel().asLongStream().reduce(0L, Long::sum);
  }

  private boolean isPrime(int candidate) {
    if (candidate < 2) {
      return false;
    }
    for (int divisor = 2; (long) divisor * divisor <= candidate; divisor++) {
      if (candidate % divisor == 0) {
        return false;
      }
    }
    return true;
  }
}
