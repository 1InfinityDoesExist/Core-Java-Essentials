package com.codivora.education.waitnotify.service;

import com.codivora.education.waitnotify.domain.BoundedBuffer;
import com.codivora.education.waitnotify.dto.ConsumeResponse;
import com.codivora.education.waitnotify.dto.ProduceRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import org.springframework.stereotype.Service;

@Service
public class WaitNotifyService {
  public ConsumeResponse waitNotify(ProduceRequest request) {
    List<String> items = validate(request);
    BoundedBuffer<String> buffer = new BoundedBuffer<>(request.capacity());
    List<String> consumed = Collections.synchronizedList(new ArrayList<>());

    Thread producer =
        new Thread(
            () -> {
              for (String item : items) {
                putQuietly(buffer, item);
              }
            });
    Thread consumer =
        new Thread(
            () -> {
              for (int i = 0; i < items.size(); i++) {
                consumed.add(takeQuietly(buffer));
              }
            });
    producer.start();
    consumer.start();
    joinQuietly(producer);
    joinQuietly(consumer);

    List<String> result = new ArrayList<>(consumed);
    return new ConsumeResponse(
        "synchronized wait/notify BoundedBuffer",
        request.capacity(),
        items,
        result,
        items.equals(result),
        "put and take wait inside a WHILE loop so a spurious wakeup or a stolen item re-checks the "
            + "condition; notifyAll wakes both producers and consumers waiting on the buffer");
  }

  public ConsumeResponse blockingQueue(ProduceRequest request) {
    List<String> items = validate(request);
    BlockingQueue<String> queue = new ArrayBlockingQueue<>(request.capacity());
    List<String> consumed = Collections.synchronizedList(new ArrayList<>());

    Thread producer =
        new Thread(
            () -> {
              for (String item : items) {
                offerQuietly(queue, item);
              }
            });
    Thread consumer =
        new Thread(
            () -> {
              for (int i = 0; i < items.size(); i++) {
                consumed.add(pollQuietly(queue));
              }
            });
    producer.start();
    consumer.start();
    joinQuietly(producer);
    joinQuietly(consumer);

    List<String> result = new ArrayList<>(consumed);
    return new ConsumeResponse(
        "ArrayBlockingQueue put/take",
        request.capacity(),
        items,
        result,
        items.equals(result),
        "a BlockingQueue encapsulates the same wait/notify handshake behind put and take, so "
            + "application code never touches a monitor");
  }

  private List<String> validate(ProduceRequest request) {
    if (request.capacity() < 1 || request.capacity() > 1000) {
      throw new IllegalArgumentException("capacity must be between 1 and 1000");
    }
    if (request.items() == null || request.items().isEmpty() || request.items().size() > 10000) {
      throw new IllegalArgumentException("items must have between 1 and 10000 entries");
    }
    return request.items();
  }

  private static void putQuietly(BoundedBuffer<String> buffer, String item) {
    try {
      buffer.put(item);
    } catch (InterruptedException interrupted) {
      Thread.currentThread().interrupt();
      throw new IllegalStateException("producer interrupted", interrupted);
    }
  }

  private static String takeQuietly(BoundedBuffer<String> buffer) {
    try {
      return buffer.take();
    } catch (InterruptedException interrupted) {
      Thread.currentThread().interrupt();
      throw new IllegalStateException("consumer interrupted", interrupted);
    }
  }

  private static void offerQuietly(BlockingQueue<String> queue, String item) {
    try {
      queue.put(item);
    } catch (InterruptedException interrupted) {
      Thread.currentThread().interrupt();
      throw new IllegalStateException("producer interrupted", interrupted);
    }
  }

  private static String pollQuietly(BlockingQueue<String> queue) {
    try {
      return queue.take();
    } catch (InterruptedException interrupted) {
      Thread.currentThread().interrupt();
      throw new IllegalStateException("consumer interrupted", interrupted);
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
