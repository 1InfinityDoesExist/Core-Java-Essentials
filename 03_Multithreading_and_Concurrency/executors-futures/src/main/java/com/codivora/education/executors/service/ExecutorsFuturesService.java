package com.codivora.education.executors.service;

import com.codivora.education.executors.dto.FillOrderResponse;
import com.codivora.education.executors.dto.PipelineResponse;
import com.codivora.education.executors.dto.SquareRequest;
import com.codivora.education.executors.dto.SquareResponse;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.springframework.stereotype.Service;

@Service
public class ExecutorsFuturesService {
  public SquareResponse square(SquareRequest request) {
    if (request.values() == null || request.values().isEmpty() || request.values().size() > 1000) {
      throw new IllegalArgumentException("values must have between 1 and 1000 entries");
    }
    ExecutorService pool = Executors.newFixedThreadPool(4);
    try {
      List<Future<Integer>> futures = new ArrayList<>();
      for (int value : request.values()) {
        int input = value;
        futures.add(pool.submit(() -> input * input));
      }
      List<Integer> results = new ArrayList<>();
      for (Future<Integer> future : futures) {
        results.add(getQuietly(future));
      }
      return new SquareResponse(
          request.values(),
          results,
          "submit hands each Callable to a pooled thread and returns a Future; get blocks until the "
              + "result is ready");
    } finally {
      pool.shutdown();
    }
  }

  public PipelineResponse pipeline() {
    List<String> steps = new ArrayList<>();
    CompletableFuture<BigDecimal> priceFuture =
        CompletableFuture.supplyAsync(
            () -> {
              steps.add("supplyAsync: fetch price");
              return new BigDecimal("100.00");
            });
    CompletableFuture<BigDecimal> taxFuture =
        CompletableFuture.supplyAsync(
            () -> {
              steps.add("supplyAsync: fetch tax");
              return new BigDecimal("18.00");
            });
    CompletableFuture<BigDecimal> totalFuture = priceFuture.thenCombine(taxFuture, BigDecimal::add);
    CompletableFuture<String> receiptFuture = totalFuture.thenApply(total -> "TOTAL=" + total);
    CompletableFuture.allOf(priceFuture, taxFuture, totalFuture, receiptFuture).join();
    steps.add("thenCombine: price + tax");
    steps.add("thenApply: build receipt");
    steps.add("allOf: wait for the whole pipeline");
    return new PipelineResponse(
        joinQuietly(priceFuture),
        joinQuietly(taxFuture),
        joinQuietly(totalFuture),
        joinQuietly(receiptFuture),
        steps,
        "CompletableFuture composes non-blocking stages: two async fetches combine, then transform, "
            + "and allOf waits for the pipeline without blocking a thread per stage");
  }

  public FillOrderResponse fillOrder() {
    int core = 2;
    int max = 4;
    int queueCapacity = 2;
    int submitted = 10;
    ThreadPoolExecutor pool =
        new ThreadPoolExecutor(
            core,
            max,
            60,
            TimeUnit.SECONDS,
            new ArrayBlockingQueue<>(queueCapacity),
            new ThreadPoolExecutor.AbortPolicy());
    CountDownLatch gate = new CountDownLatch(1);
    int accepted = 0;
    int rejected = 0;
    for (int i = 0; i < submitted; i++) {
      try {
        pool.execute(() -> awaitQuietly(gate));
        accepted++;
      } catch (RejectedExecutionException rejectedException) {
        rejected++;
      }
    }
    gate.countDown();
    pool.shutdown();
    awaitTerminationQuietly(pool);
    return new FillOrderResponse(
        core,
        max,
        queueCapacity,
        submitted,
        accepted,
        rejected,
        "the fill order is core -> queue -> max -> reject; with core 2, queue 2, max 4 the pool "
            + "accepts 6 and rejects the rest, which is why an unbounded queue would never reach max");
  }

  private static Integer getQuietly(Future<Integer> future) {
    try {
      return future.get();
    } catch (InterruptedException interrupted) {
      Thread.currentThread().interrupt();
      throw new IllegalStateException("interrupted while getting result", interrupted);
    } catch (ExecutionException failure) {
      throw new IllegalStateException("task failed", failure);
    }
  }

  private static <T> T joinQuietly(CompletableFuture<T> future) {
    return future.join();
  }

  private static void awaitQuietly(CountDownLatch gate) {
    try {
      gate.await();
    } catch (InterruptedException interrupted) {
      Thread.currentThread().interrupt();
    }
  }

  private static void awaitTerminationQuietly(ThreadPoolExecutor pool) {
    try {
      pool.awaitTermination(5, TimeUnit.SECONDS);
    } catch (InterruptedException interrupted) {
      Thread.currentThread().interrupt();
      throw new IllegalStateException("interrupted while awaiting pool termination", interrupted);
    }
  }
}
