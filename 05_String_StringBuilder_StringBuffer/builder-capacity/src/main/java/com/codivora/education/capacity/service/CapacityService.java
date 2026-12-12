package com.codivora.education.capacity.service;

import com.codivora.education.capacity.dto.GrowthResponse;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CapacityService {
  public GrowthResponse growth(int chars) {
    if (chars < 1 || chars > 100_000) {
      throw new IllegalArgumentException("chars must be between 1 and 100000");
    }
    StringBuilder builder = new StringBuilder();
    int startCapacity = builder.capacity();
    int lastCapacity = startCapacity;
    List<String> events = new ArrayList<>();
    for (int i = 1; i <= chars; i++) {
      builder.append('x');
      if (builder.capacity() != lastCapacity) {
        events.add(
            "at length "
                + builder.length()
                + " capacity grew "
                + lastCapacity
                + " -> "
                + builder.capacity());
        lastCapacity = builder.capacity();
      }
    }
    return new GrowthResponse(startCapacity, events, builder.capacity());
  }

  public GrowthResponse presized(int capacity, int chars) {
    if (capacity < 1 || capacity > 1_000_000) {
      throw new IllegalArgumentException("capacity must be between 1 and 1000000");
    }
    if (chars < 1 || chars > capacity) {
      throw new IllegalArgumentException("chars must be between 1 and capacity");
    }
    StringBuilder builder = new StringBuilder(capacity);
    int startCapacity = builder.capacity();
    int lastCapacity = startCapacity;
    List<String> events = new ArrayList<>();
    for (int i = 1; i <= chars; i++) {
      builder.append('x');
      if (builder.capacity() != lastCapacity) {
        events.add("unexpected growth to " + builder.capacity());
        lastCapacity = builder.capacity();
      }
    }
    if (events.isEmpty()) {
      events.add("no reallocation: the presized buffer held all " + chars + " chars");
    }
    return new GrowthResponse(startCapacity, events, builder.capacity());
  }
}
