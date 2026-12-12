package com.codivora.education.ordering.domain;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class LruCache<K, V> extends LinkedHashMap<K, V> {
  private static final long serialVersionUID = 1L;
  private final int capacity;
  private final transient List<K> evicted = new ArrayList<>();

  public LruCache(int capacity) {
    super(16, 0.75f, true);
    this.capacity = capacity;
  }

  @Override
  protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
    boolean shouldEvict = size() > capacity;
    if (shouldEvict) {
      evicted.add(eldest.getKey());
    }
    return shouldEvict;
  }

  public List<K> evicted() {
    return evicted;
  }
}
