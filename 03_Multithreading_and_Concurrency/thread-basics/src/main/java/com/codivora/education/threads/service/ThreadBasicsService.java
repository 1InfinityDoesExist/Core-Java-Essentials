package com.codivora.education.threads.service;

import com.codivora.education.threads.dto.CallableResponse;
import com.codivora.education.threads.dto.LifecycleResponse;
import com.codivora.education.threads.dto.RunVsStartResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;
import org.springframework.stereotype.Service;

@Service
public class ThreadBasicsService {
  public RunVsStartResponse runVsStart() {
    String caller = Thread.currentThread().getName();
    AtomicReference<String> runThread = new AtomicReference<>();
    AtomicReference<String> startThread = new AtomicReference<>();

    Runnable task = () -> runThread.set(Thread.currentThread().getName());
    task.run();

    Runnable startTask = () -> startThread.set(Thread.currentThread().getName());
    Thread worker = new Thread(startTask, "demo-worker");
    worker.start();
    joinQuietly(worker);

    return new RunVsStartResponse(
        caller,
        runThread.get(),
        startThread.get(),
        !caller.equals(startThread.get()),
        "calling run() executes the body on the current thread; only start() spawns a new thread, "
            + "which is why calling run() by mistake is single-threaded");
  }

  public CallableResponse callable(int input) throws InterruptedException, ExecutionException {
    ExecutorService pool = Executors.newSingleThreadExecutor();
    try {
      Callable<Integer> task = () -> input * input;
      Future<Integer> future = pool.submit(task);
      int result = future.get();
      return new CallableResponse(
          input,
          result,
          "pool thread",
          "Runnable.run returns void; Callable.call returns a value through a Future and may throw "
              + "checked exceptions");
    } finally {
      pool.shutdown();
    }
  }

  public LifecycleResponse lifecycle() {
    Object monitor = new Object();
    CountDownLatch entered = new CountDownLatch(1);
    Thread worker =
        new Thread(
            () -> {
              entered.countDown();
              synchronized (monitor) {
                try {
                  monitor.wait();
                } catch (InterruptedException interrupted) {
                  Thread.currentThread().interrupt();
                }
              }
            },
            "lifecycle-worker");

    List<String> observed = new ArrayList<>();
    observed.add("after new: " + worker.getState());
    worker.start();
    awaitQuietly(entered);
    observed.add("after start, parked in wait(): " + waitUntilWaiting(worker));
    synchronized (monitor) {
      monitor.notifyAll();
    }
    joinQuietly(worker);
    observed.add("after run() returned: " + worker.getState());
    return new LifecycleResponse(
        observed,
        "a thread moves NEW -> RUNNABLE -> WAITING (on wait/join) -> TERMINATED; it cannot be "
            + "restarted once terminated");
  }

  private Thread.State waitUntilWaiting(Thread worker) {
    long deadline = System.nanoTime() + 1_000_000_000L;
    while (System.nanoTime() < deadline) {
      Thread.State state = worker.getState();
      if (state == Thread.State.WAITING || state == Thread.State.TERMINATED) {
        return state;
      }
      Thread.onSpinWait();
    }
    return worker.getState();
  }

  private static void joinQuietly(Thread worker) {
    try {
      worker.join();
    } catch (InterruptedException interrupted) {
      Thread.currentThread().interrupt();
      throw new IllegalStateException("interrupted while joining", interrupted);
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
}
