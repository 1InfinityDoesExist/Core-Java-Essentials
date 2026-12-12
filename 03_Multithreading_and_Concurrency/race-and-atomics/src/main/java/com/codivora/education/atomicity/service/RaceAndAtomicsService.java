package com.codivora.education.atomicity.service;

import com.codivora.education.atomicity.domain.PlainCounter;
import com.codivora.education.atomicity.domain.SynchronizedCounter;
import com.codivora.education.atomicity.domain.VolatileCounter;
import com.codivora.education.atomicity.dto.AbaResponse;
import com.codivora.education.atomicity.dto.CasLoopRequest;
import com.codivora.education.atomicity.dto.CasLoopResponse;
import com.codivora.education.atomicity.dto.RaceRequest;
import com.codivora.education.atomicity.dto.RaceResponse;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicStampedReference;
import java.util.concurrent.atomic.LongAdder;
import org.springframework.stereotype.Service;

@Service
public class RaceAndAtomicsService {
  public RaceResponse unsafe(RaceRequest request) {
    validate(request);
    PlainCounter counter = new PlainCounter();
    runConcurrently(request, counter::increment);
    return response(
        "plain long counter++",
        request,
        counter.value(),
        "count++ is read-modify-write; threads interleave and overwrite each other, so updates "
            + "are lost with no error");
  }

  public RaceResponse withVolatile(RaceRequest request) {
    validate(request);
    VolatileCounter counter = new VolatileCounter();
    runConcurrently(request, counter::increment);
    return response(
        "volatile long counter++",
        request,
        counter.value(),
        "volatile fixes visibility but NOT atomicity; the read-modify-write still interleaves, so "
            + "updates are still lost");
  }

  public RaceResponse withSynchronized(RaceRequest request) {
    validate(request);
    SynchronizedCounter counter = new SynchronizedCounter();
    runConcurrently(request, counter::increment);
    return response(
        "synchronized counter++",
        request,
        counter.value(),
        "synchronized makes the three steps indivisible via mutual exclusion, so every increment "
            + "counts");
  }

  public RaceResponse withAtomic(RaceRequest request) {
    validate(request);
    AtomicLong counter = new AtomicLong();
    runConcurrently(request, counter::incrementAndGet);
    return response(
        "AtomicLong.incrementAndGet",
        request,
        counter.get(),
        "incrementAndGet spins on a lock-free CAS, retrying on contention, so no update is lost "
            + "and no lock is taken");
  }

  public RaceResponse withLongAdder(RaceRequest request) {
    validate(request);
    LongAdder counter = new LongAdder();
    runConcurrently(request, counter::increment);
    return response(
        "LongAdder.increment",
        request,
        counter.sum(),
        "LongAdder stripes the count across cells so contending cores stop fighting over one cache "
            + "line; it beats AtomicLong under heavy contention");
  }

  public CasLoopResponse casLoop(CasLoopRequest request) {
    if (request.threads() < 1 || request.threads() > 64) {
      throw new IllegalArgumentException("threads must be between 1 and 64");
    }
    if (request.depositsPerThread() < 1 || request.depositsPerThread() > 1_000_000) {
      throw new IllegalArgumentException("depositsPerThread must be between 1 and 1000000");
    }
    if (request.amount() < 1 || request.amount() > 1_000_000) {
      throw new IllegalArgumentException("amount must be between 1 and 1000000");
    }
    AtomicLong balance = new AtomicLong();
    AtomicLong retries = new AtomicLong();
    long amount = request.amount();
    Runnable deposit =
        () -> {
          while (true) {
            long current = balance.get();
            if (balance.compareAndSet(current, current + amount)) {
              return;
            }
            retries.incrementAndGet();
          }
        };
    runConcurrently(request.threads(), request.depositsPerThread(), deposit);
    long expected = (long) request.threads() * request.depositsPerThread() * amount;
    return new CasLoopResponse(
        request.threads(),
        request.depositsPerThread(),
        expected,
        balance.get(),
        retries.get(),
        "each deposit reads, computes, and compareAndSets; a failed CAS means another thread won, "
            + "so it retries with the fresh value, giving lock-free correctness");
  }

  public AbaResponse aba() {
    AtomicReference<String> plain = new AtomicReference<>("A");
    String plainSeen = plain.get();
    plain.compareAndSet("A", "B");
    plain.compareAndSet("B", "A");
    boolean plainCas = plain.compareAndSet(plainSeen, "C");

    AtomicStampedReference<String> stamped = new AtomicStampedReference<>("A", 0);
    int stampSeen = stamped.getStamp();
    String stampedValueSeen = stamped.getReference();
    stamped.compareAndSet("A", "B", 0, 1);
    stamped.compareAndSet("B", "A", 1, 2);
    boolean stampedCas = stamped.compareAndSet(stampedValueSeen, "C", stampSeen, stampSeen + 1);

    return new AbaResponse(
        plainCas,
        stampedCas,
        "the value went A -> B -> A, so a plain CAS on A succeeds and is fooled; "
            + "AtomicStampedReference also checks a version stamp, so it detects the change and fails");
  }

  private RaceResponse response(String strategy, RaceRequest request, long observed, String note) {
    long expected = (long) request.threads() * request.incrementsPerThread();
    return new RaceResponse(
        strategy,
        request.threads(),
        request.incrementsPerThread(),
        expected,
        observed,
        expected - observed,
        note);
  }

  private void validate(RaceRequest request) {
    if (request.threads() < 1 || request.threads() > 64) {
      throw new IllegalArgumentException("threads must be between 1 and 64");
    }
    if (request.incrementsPerThread() < 1 || request.incrementsPerThread() > 1_000_000) {
      throw new IllegalArgumentException("incrementsPerThread must be between 1 and 1000000");
    }
  }

  private void runConcurrently(RaceRequest request, Runnable action) {
    runConcurrently(request.threads(), request.incrementsPerThread(), action);
  }

  private void runConcurrently(int threads, int perThread, Runnable action) {
    Thread[] workers = new Thread[threads];
    java.util.concurrent.CountDownLatch start = new java.util.concurrent.CountDownLatch(1);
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

  private static void awaitStart(java.util.concurrent.CountDownLatch start) {
    try {
      start.await();
    } catch (InterruptedException interrupted) {
      Thread.currentThread().interrupt();
      throw new IllegalStateException("worker interrupted before start", interrupted);
    }
  }

  private static void joinQuietly(Thread worker) {
    try {
      worker.join();
    } catch (InterruptedException interrupted) {
      Thread.currentThread().interrupt();
      throw new IllegalStateException("interrupted while joining workers", interrupted);
    }
  }
}
