package com.codivora.education.coordinators.service;

import com.codivora.education.coordinators.dto.LatchRequest;
import com.codivora.education.coordinators.dto.LatchResponse;
import com.codivora.education.coordinators.dto.SemaphoreRequest;
import com.codivora.education.coordinators.dto.SemaphoreResponse;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.stereotype.Service;

@Service
public class CoordinatorsService {
  public LatchResponse awaitAll(LatchRequest request) {
    if (request.workers() < 1 || request.workers() > 64) {
      throw new IllegalArgumentException("workers must be between 1 and 64");
    }
    CountDownLatch done = new CountDownLatch(request.workers());
    AtomicInteger completed = new AtomicInteger();
    long start = System.nanoTime();
    for (int i = 0; i < request.workers(); i++) {
      Thread worker =
          new Thread(
              () -> {
                sleepQuietly(20);
                completed.incrementAndGet();
                done.countDown();
              });
      worker.start();
    }
    awaitQuietly(done);
    long elapsedMillis = (System.nanoTime() - start) / 1_000_000;
    return new LatchResponse(
        request.workers(),
        completed.get(),
        elapsedMillis,
        "the main thread blocks on await until every worker has counted down, so it proceeds only "
            + "after all of them finished");
  }

  public SemaphoreResponse permits(SemaphoreRequest request) {
    if (request.permits() < 1 || request.permits() > 64) {
      throw new IllegalArgumentException("permits must be between 1 and 64");
    }
    if (request.workers() < 1 || request.workers() > 256) {
      throw new IllegalArgumentException("workers must be between 1 and 256");
    }
    Semaphore semaphore = new Semaphore(request.permits());
    AtomicInteger concurrent = new AtomicInteger();
    AtomicInteger maxConcurrent = new AtomicInteger();
    runConcurrently(
        request.workers(),
        () -> {
          acquireQuietly(semaphore);
          try {
            int now = concurrent.incrementAndGet();
            maxConcurrent.accumulateAndGet(now, Math::max);
            sleepQuietly(10);
            concurrent.decrementAndGet();
          } finally {
            semaphore.release();
          }
        });
    return new SemaphoreResponse(
        request.permits(),
        request.workers(),
        maxConcurrent.get(),
        maxConcurrent.get() <= request.permits(),
        "a Semaphore hands out a fixed number of permits, so no more than that many workers run the "
            + "guarded section at once, throttling concurrency to the permit count");
  }

  private void runConcurrently(int workers, Runnable action) {
    Thread[] threads = new Thread[workers];
    CountDownLatch start = new CountDownLatch(1);
    for (int i = 0; i < workers; i++) {
      threads[i] =
          new Thread(
              () -> {
                awaitQuietly(start);
                action.run();
              });
      threads[i].start();
    }
    start.countDown();
    for (Thread thread : threads) {
      joinQuietly(thread);
    }
  }

  private static void acquireQuietly(Semaphore semaphore) {
    try {
      semaphore.acquire();
    } catch (InterruptedException interrupted) {
      Thread.currentThread().interrupt();
      throw new IllegalStateException("interrupted while acquiring a permit", interrupted);
    }
  }

  private static void sleepQuietly(long millis) {
    try {
      Thread.sleep(millis);
    } catch (InterruptedException interrupted) {
      Thread.currentThread().interrupt();
    }
  }

  private static void awaitQuietly(CountDownLatch latch) {
    try {
      latch.await();
    } catch (InterruptedException interrupted) {
      Thread.currentThread().interrupt();
      throw new IllegalStateException("interrupted while awaiting", interrupted);
    }
  }

  private static void joinQuietly(Thread worker) {
    try {
      worker.join();
    } catch (InterruptedException interrupted) {
      Thread.currentThread().interrupt();
      throw new IllegalStateException("interrupted while joining", interrupted);
    }
  }
}
