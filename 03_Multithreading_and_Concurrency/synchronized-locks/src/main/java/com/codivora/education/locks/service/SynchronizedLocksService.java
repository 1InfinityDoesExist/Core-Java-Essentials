package com.codivora.education.locks.service;

import com.codivora.education.locks.domain.Bank;
import com.codivora.education.locks.dto.ReentrancyResponse;
import com.codivora.education.locks.dto.SynchronizedTransferResponse;
import com.codivora.education.locks.dto.TransferLoadRequest;
import com.codivora.education.locks.dto.TryLockResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import org.springframework.stereotype.Service;

@Service
public class SynchronizedLocksService {
  public SynchronizedTransferResponse synchronizedTransfer(TransferLoadRequest request) {
    if (request.threads() < 1 || request.threads() > 64) {
      throw new IllegalArgumentException("threads must be between 1 and 64");
    }
    if (request.transfersPerThread() < 1 || request.transfersPerThread() > 1_000_000) {
      throw new IllegalArgumentException("transfersPerThread must be between 1 and 1000000");
    }
    long amount = request.amount() < 1 ? 1 : request.amount();
    Bank bank = new Bank(1_000_000_000L, 1_000_000_000L);
    long initialTotal = bank.total();
    runConcurrently(
        request.threads(),
        () -> {
          for (int i = 0; i < request.transfersPerThread(); i++) {
            bank.transferAtoB(amount);
          }
        });
    long finalTotal = bank.total();
    return new SynchronizedTransferResponse(
        request.threads(),
        request.transfersPerThread(),
        initialTotal,
        finalTotal,
        initialTotal == finalTotal,
        "the synchronized transfer holds the object's intrinsic monitor, so the two-field update is "
            + "atomic and money is conserved no matter how the threads interleave");
  }

  public TryLockResponse tryLock() {
    ReentrantLock lock = new ReentrantLock();
    AtomicBoolean acquiredWhenHeld = new AtomicBoolean(true);
    long[] waited = new long[1];
    lock.lock();
    try {
      Thread contender =
          new Thread(
              () -> {
                long start = System.nanoTime();
                try {
                  boolean got = lock.tryLock(100, TimeUnit.MILLISECONDS);
                  acquiredWhenHeld.set(got);
                  if (got) {
                    lock.unlock();
                  }
                } catch (InterruptedException interrupted) {
                  Thread.currentThread().interrupt();
                }
                waited[0] = (System.nanoTime() - start) / 1_000_000;
              });
      contender.start();
      joinQuietly(contender);
    } finally {
      lock.unlock();
    }
    boolean acquiredWhenFree = lock.tryLock();
    if (acquiredWhenFree) {
      lock.unlock();
    }
    return new TryLockResponse(
        acquiredWhenFree,
        acquiredWhenHeld.get(),
        waited[0],
        "tryLock with a timeout waits a bounded time and then gives up instead of blocking forever; "
            + "here it times out while the lock is held and succeeds once the lock is free");
  }

  public ReentrancyResponse reentrancy() {
    ReentrantLock lock = new ReentrantLock();
    List<Integer> holdCounts = new ArrayList<>();
    lock.lock();
    holdCounts.add(lock.getHoldCount());
    lock.lock();
    holdCounts.add(lock.getHoldCount());
    lock.unlock();
    holdCounts.add(lock.getHoldCount());
    lock.unlock();
    holdCounts.add(lock.getHoldCount());
    return new ReentrancyResponse(
        holdCounts,
        "a thread can re-acquire a lock it already holds; a hold count tracks the depth and the lock "
            + "is released only when it returns to zero");
  }

  private void runConcurrently(int threads, Runnable action) {
    Thread[] workers = new Thread[threads];
    java.util.concurrent.CountDownLatch start = new java.util.concurrent.CountDownLatch(1);
    for (int i = 0; i < threads; i++) {
      workers[i] =
          new Thread(
              () -> {
                awaitStart(start);
                action.run();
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
      throw new IllegalStateException("interrupted while joining", interrupted);
    }
  }
}
