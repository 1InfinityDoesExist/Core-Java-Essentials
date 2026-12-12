package com.codivora.education.buffer.service;

import com.codivora.education.buffer.dto.PerfResponse;
import com.codivora.education.buffer.dto.ThreadSafetyResponse;
import org.springframework.stereotype.Service;

@Service
public class BuilderVsBufferService {
  public ThreadSafetyResponse threadSafety(int threads, int appendsPerThread) {
    if (threads < 2 || threads > 64) {
      throw new IllegalArgumentException("threads must be between 2 and 64");
    }
    if (appendsPerThread < 1 || appendsPerThread > 100_000) {
      throw new IllegalArgumentException("appendsPerThread must be between 1 and 100000");
    }
    int expected = threads * appendsPerThread;
    StringBuffer safe = new StringBuffer();
    hammer(threads, appendsPerThread, () -> safe.append('x'));

    StringBuilder unsafe = new StringBuilder();
    int unsafeLength;
    String note;
    try {
      hammer(threads, appendsPerThread, () -> unsafe.append('x'));
      unsafeLength = unsafe.length();
      note =
          unsafeLength == expected
              ? "StringBuilder happened to match this run, but the race is still there"
              : "StringBuilder lost updates because append is not synchronized";
    } catch (RuntimeException race) {
      unsafeLength = -1;
      note = "StringBuilder threw under the data race: " + race.getClass().getSimpleName();
    }
    return new ThreadSafetyResponse(expected, safe.length(), unsafeLength, note);
  }

  public PerfResponse singleThreadedPerf(int appends) {
    if (appends < 1 || appends > 50_000_000) {
      throw new IllegalArgumentException("appends must be between 1 and 50000000");
    }
    long startBuffer = System.nanoTime();
    StringBuffer buffer = new StringBuffer();
    for (int i = 0; i < appends; i++) {
      buffer.append('x');
    }
    long bufferMillis = (System.nanoTime() - startBuffer) / 1_000_000;

    long startBuilder = System.nanoTime();
    StringBuilder builder = new StringBuilder();
    for (int i = 0; i < appends; i++) {
      builder.append('x');
    }
    long builderMillis = (System.nanoTime() - startBuilder) / 1_000_000;

    return new PerfResponse(
        appends,
        bufferMillis,
        builderMillis,
        "single-threaded, StringBuilder wins because it pays no synchronization cost");
  }

  private void hammer(int threads, int perThread, Runnable append) {
    Thread[] workers = new Thread[threads];
    for (int i = 0; i < threads; i++) {
      workers[i] =
          new Thread(
              () -> {
                for (int j = 0; j < perThread; j++) {
                  append.run();
                }
              });
      workers[i].start();
    }
    for (Thread worker : workers) {
      join(worker);
    }
  }

  private void join(Thread worker) {
    try {
      worker.join();
    } catch (InterruptedException interrupted) {
      Thread.currentThread().interrupt();
      throw new IllegalStateException("interrupted while joining", interrupted);
    }
  }
}
