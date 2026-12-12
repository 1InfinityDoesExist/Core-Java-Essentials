package com.codivora.education.deadlock.service;

import com.codivora.education.deadlock.dto.DeadlockResponse;
import com.codivora.education.deadlock.dto.FixedResponse;
import java.lang.management.ManagementFactory;
import java.lang.management.ThreadInfo;
import java.lang.management.ThreadMXBean;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import org.springframework.stereotype.Service;

@Service
public class DeadlockService {
  public DeadlockResponse demo() {
    ReentrantLock accountA = new ReentrantLock();
    ReentrantLock accountB = new ReentrantLock();
    CyclicBarrier barrier = new CyclicBarrier(2);

    Thread transferAtoB =
        new Thread(() -> lockInOppositeOrder(accountA, accountB, barrier), "transfer-A-to-B");
    Thread transferBtoA =
        new Thread(() -> lockInOppositeOrder(accountB, accountA, barrier), "transfer-B-to-A");
    transferAtoB.start();
    transferBtoA.start();

    ThreadMXBean threadBean = ManagementFactory.getThreadMXBean();
    long[] deadlocked = null;
    for (int attempt = 0; attempt < 50 && deadlocked == null; attempt++) {
      deadlocked = threadBean.findDeadlockedThreads();
      if (deadlocked == null) {
        sleepQuietly(20);
      }
    }
    boolean detected = deadlocked != null;
    List<String> involved = new ArrayList<>();
    if (detected) {
      for (ThreadInfo info : threadBean.getThreadInfo(deadlocked)) {
        involved.add(info.getThreadName() + " waiting on " + info.getLockName());
      }
    }

    transferAtoB.interrupt();
    transferBtoA.interrupt();
    joinQuietly(transferAtoB);
    joinQuietly(transferBtoA);

    return new DeadlockResponse(
        detected,
        involved,
        true,
        "each thread grabbed its first lock, then blocked forever wanting the other; ThreadMXBean "
            + "found the wait-for cycle, and interrupting the interruptible locks broke it");
  }

  public FixedResponse fixed() {
    ReentrantLock accountA = new ReentrantLock();
    ReentrantLock accountB = new ReentrantLock();
    AtomicInteger completed = new AtomicInteger();

    Runnable orderedTransfer = () -> lockInGlobalOrder(accountA, accountB, completed);
    Thread transferAtoB = new Thread(orderedTransfer, "transfer-A-to-B");
    Thread transferBtoA = new Thread(orderedTransfer, "transfer-B-to-A");
    transferAtoB.start();
    transferBtoA.start();
    joinQuietly(transferAtoB);
    joinQuietly(transferBtoA);

    return new FixedResponse(
        false,
        completed.get() == 2,
        "both threads acquire the two locks in the same global order, so a wait-for cycle can never "
            + "form; they serialize on the first lock and both transfers complete");
  }

  private void lockInOppositeOrder(
      ReentrantLock first, ReentrantLock second, CyclicBarrier barrier) {
    try {
      first.lockInterruptibly();
    } catch (InterruptedException interrupted) {
      Thread.currentThread().interrupt();
      return;
    }
    try {
      barrier.await();
      second.lockInterruptibly();
      second.unlock();
    } catch (InterruptedException | BrokenBarrierException interrupted) {
      Thread.currentThread().interrupt();
    } finally {
      first.unlock();
    }
  }

  private void lockInGlobalOrder(
      ReentrantLock accountA, ReentrantLock accountB, AtomicInteger completed) {
    accountA.lock();
    try {
      accountB.lock();
      try {
        completed.incrementAndGet();
      } finally {
        accountB.unlock();
      }
    } finally {
      accountA.unlock();
    }
  }

  private static void sleepQuietly(long millis) {
    try {
      Thread.sleep(millis);
    } catch (InterruptedException interrupted) {
      Thread.currentThread().interrupt();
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
