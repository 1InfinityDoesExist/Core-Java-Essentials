package com.codivora.education.infinite.service;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;
import org.springframework.stereotype.Service;

@Service
public class InfiniteStreamsService {
  public List<Integer> naturals(int n) {
    guard(n);
    return Stream.iterate(1, value -> value + 1).limit(n).toList();
  }

  public List<Long> fibonacci(int n) {
    guard(n);
    return Stream.iterate(new long[] {0, 1}, pair -> new long[] {pair[1], pair[0] + pair[1]})
        .limit(n)
        .map(pair -> pair[0])
        .toList();
  }

  public List<Long> backoff(int steps) {
    guard(steps);
    return Stream.iterate(1000L, delay -> delay * 2).limit(steps).toList();
  }

  public List<Integer> takeWhileBelow(int bound) {
    guard(bound);
    return Stream.iterate(1, value -> value + 1).takeWhile(value -> value <= bound).toList();
  }

  public List<Integer> dropWhileBelow(int bound) {
    guard(bound);
    return Stream.iterate(1, value -> value + 1)
        .dropWhile(value -> value < bound)
        .limit(5)
        .toList();
  }

  public List<String> tokens(int n) {
    guard(n);
    AtomicInteger sequence = new AtomicInteger(1000);
    return Stream.generate(() -> "TKN-" + sequence.getAndIncrement()).limit(n).toList();
  }

  private void guard(int n) {
    if (n < 1 || n > 1000) {
      throw new IllegalArgumentException("count must be between 1 and 1000");
    }
  }
}
