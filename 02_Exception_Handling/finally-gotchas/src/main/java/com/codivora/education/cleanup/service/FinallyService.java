package com.codivora.education.cleanup.service;

import com.codivora.education.cleanup.dto.AlwaysRunsResponse;
import com.codivora.education.cleanup.dto.ReturnOverrideResponse;
import com.codivora.education.cleanup.dto.ThrowMasksResponse;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class FinallyService {
  public ReturnOverrideResponse returnOverride() {
    int actual = overridingReturn();
    return new ReturnOverrideResponse(
        1,
        actual,
        "the try tried to return 1, but a return inside finally overwrites it, so the caller sees "
            + actual
            + "; never return from finally");
  }

  public ThrowMasksResponse throwMasks() {
    String seenByCaller;
    try {
      try {
        throw new RuntimeException("primary business failure");
      } finally {
        throw new IllegalStateException("cleanup failure");
      }
    } catch (Throwable thrown) {
      seenByCaller = thrown.getMessage();
    }
    return new ThrowMasksResponse(
        "primary business failure",
        seenByCaller,
        !seenByCaller.equals("primary business failure"),
        "a throw inside finally replaces the original exception with no trace; plain finally does "
            + "not suppress, unlike try-with-resources");
  }

  public AlwaysRunsResponse alwaysRuns() {
    List<String> trace = new ArrayList<>();
    try {
      trace.add("A normal: try body ran");
    } finally {
      trace.add("A normal: finally ran");
    }
    try {
      trace.add("B caught: try body threw");
      throw new RuntimeException("handled locally");
    } catch (RuntimeException handled) {
      trace.add("B caught: catch ran");
    } finally {
      trace.add("B caught: finally ran");
    }
    try {
      try {
        trace.add("C propagate: try body threw with no local catch");
        throw new RuntimeException("propagating");
      } finally {
        trace.add("C propagate: finally ran on the way out");
      }
    } catch (RuntimeException propagated) {
      trace.add("C propagate: reached the outer catch");
    }
    return new AlwaysRunsResponse(
        trace, "finally runs on the normal, caught, and propagating paths every time");
  }

  private int overridingReturn() {
    try {
      return 1;
    } finally {
      return 2;
    }
  }
}
