package com.codivora.education.resources.service;

import com.codivora.education.resources.domain.TrackingResource;
import com.codivora.education.resources.dto.CloseOrderResponse;
import com.codivora.education.resources.dto.MaskingResponse;
import com.codivora.education.resources.dto.SuppressedResponse;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class TryWithResourcesService {
  public CloseOrderResponse closeOrder() {
    List<String> events = new ArrayList<>();
    try (TrackingResource first = new TrackingResource("connection", false, events);
        TrackingResource second = new TrackingResource("statement", false, events);
        TrackingResource third = new TrackingResource("resultSet", false, events)) {
      first.use();
      second.use();
      third.use();
    }
    return new CloseOrderResponse(
        events,
        "resources close in reverse order of opening (last opened, first closed), which mirrors "
            + "correctly nested manual finally blocks");
  }

  public SuppressedResponse suppressed() {
    List<String> events = new ArrayList<>();
    String primary = null;
    List<String> suppressed = new ArrayList<>();
    try {
      try (TrackingResource resource = new TrackingResource("connection", true, events)) {
        resource.use();
        throw new RuntimeException("business logic failed");
      }
    } catch (RuntimeException exception) {
      primary = exception.getMessage();
      suppressed = Arrays.stream(exception.getSuppressed()).map(Throwable::getMessage).toList();
    }
    return new SuppressedResponse(
        primary,
        suppressed,
        events,
        "the body exception wins the stack trace; the failing close is attached as a suppressed "
            + "exception via getSuppressed, so nothing is lost");
  }

  public MaskingResponse oldFinallyMasking() {
    String seenByCaller;
    try {
      try {
        throw new RuntimeException("business logic failed");
      } finally {
        throw new IllegalStateException("close failed for connection");
      }
    } catch (Throwable thrown) {
      seenByCaller = thrown.getMessage();
    }
    return new MaskingResponse(
        "business logic failed",
        seenByCaller,
        !seenByCaller.equals("business logic failed"),
        "a throw inside a hand-written finally replaces the original exception with no trace; "
            + "plain finally does not suppress, which is exactly the bug try-with-resources fixes");
  }
}
