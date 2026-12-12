package com.codivora.education.primitives.service;

import com.codivora.education.primitives.dto.StatsResponse;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import org.springframework.stereotype.Service;

@Service
public class PrimitiveStreamsService {
  private static final int[] READINGS = {21, 19, 24, 30, 18, 27, 22, 25};
  private static final double[] TEMPERATURES = {21.5, 19.2, 24.8, 30.1, 18.6};

  public long rangeSum(int n) {
    guard(n);
    return IntStream.rangeClosed(1, n).asLongStream().sum();
  }

  public StatsResponse readingStats() {
    IntSummaryStatistics stats = IntStream.of(READINGS).summaryStatistics();
    return new StatsResponse(
        stats.getCount(), stats.getMin(), stats.getMax(), stats.getSum(), stats.getAverage());
  }

  public double readingAverage() {
    return IntStream.of(READINGS).average().orElse(0.0);
  }

  public double maxTemperature() {
    return DoubleStream.of(TEMPERATURES).max().orElse(0.0);
  }

  public List<Integer> boxed(int n) {
    guard(n);
    return IntStream.rangeClosed(1, n).boxed().toList();
  }

  public long factorial(int n) {
    if (n < 1 || n > 20) {
      throw new IllegalArgumentException("n must be between 1 and 20");
    }
    return LongStream.rangeClosed(1, n).reduce(1L, (left, right) -> left * right);
  }

  private void guard(int n) {
    if (n < 1 || n > 1_000_000) {
      throw new IllegalArgumentException("n must be between 1 and 1000000");
    }
  }
}
