package com.codivora.education.visibility.service;

import com.codivora.education.visibility.domain.PlainStopFlag;
import com.codivora.education.visibility.domain.StopFlag;
import com.codivora.education.visibility.domain.VolatileStopFlag;
import com.codivora.education.visibility.dto.VisibilityResponse;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Service;

@Service
public class VisibilityService {
  private static final long DEADLINE_NANOS = 2_000_000_000L;
  private static final long SIGNAL_DELAY_MILLIS = 100L;

  public VisibilityResponse plainFlag() {
    return run(
        new PlainStopFlag(),
        "plain boolean",
        "a plain field carries no happens-before edge; on this JVM the loop read is hoisted, so the "
            + "worker never sees the signal and only stops at the safety deadline");
  }

  public VisibilityResponse volatileFlag() {
    return run(
        new VolatileStopFlag(),
        "volatile boolean",
        "a volatile read reloads from main memory every iteration, so the worker sees the signal "
            + "almost immediately and stops well before the deadline");
  }

  private VisibilityResponse run(StopFlag flag, String type, String note) {
    AtomicLong iterations = new AtomicLong();
    AtomicBoolean sawSignal = new AtomicBoolean();
    Thread worker =
        new Thread(
            () -> {
              long count = 0;
              boolean exitedOnSignal = false;
              long deadline = System.nanoTime() + DEADLINE_NANOS;
              while (true) {
                if (flag.isStopped()) {
                  exitedOnSignal = true;
                  break;
                }
                if (System.nanoTime() >= deadline) {
                  break;
                }
                count++;
              }
              iterations.set(count);
              sawSignal.set(exitedOnSignal);
            },
            "visibility-worker");

    long start = System.nanoTime();
    worker.start();
    sleepQuietly();
    flag.stop();
    joinQuietly(worker);
    long elapsedMillis = (System.nanoTime() - start) / 1_000_000;
    return new VisibilityResponse(type, sawSignal.get(), elapsedMillis, iterations.get(), note);
  }

  private static void sleepQuietly() {
    try {
      Thread.sleep(SIGNAL_DELAY_MILLIS);
    } catch (InterruptedException interrupted) {
      Thread.currentThread().interrupt();
      throw new IllegalStateException("interrupted before signalling", interrupted);
    }
  }

  private static void joinQuietly(Thread worker) {
    try {
      worker.join();
    } catch (InterruptedException interrupted) {
      Thread.currentThread().interrupt();
      throw new IllegalStateException("interrupted while joining worker", interrupted);
    }
  }
}
