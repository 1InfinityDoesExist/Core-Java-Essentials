package com.codivora.education.hashmap.domain;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public final class TeachingHashMap<K, V> {
  public static final int DEFAULT_CAPACITY = 16;
  public static final float LOAD_FACTOR = 0.75f;
  public static final int TREEIFY_THRESHOLD = 8;
  public static final int MIN_TREEIFY_CAPACITY = 64;

  private static final class Entry<K, V> {
    private final int hash;
    private final K key;
    private V value;

    private Entry(int hash, K key, V value) {
      this.hash = hash;
      this.key = key;
      this.value = value;
    }
  }

  private static final class Bin<K, V> {
    private final List<Entry<K, V>> entries = new ArrayList<>();
    private boolean treeified;
  }

  private Bin<K, V>[] table;
  private int size;
  private int resizeCount;
  private int treeifyCount;
  private int lastResizeStayed;
  private int lastResizeMoved;

  @SuppressWarnings("unchecked")
  public TeachingHashMap() {
    table = (Bin<K, V>[]) new Bin[DEFAULT_CAPACITY];
  }

  public static int spread(int hashCode) {
    return hashCode ^ (hashCode >>> 16);
  }

  public static int indexFor(int spreadHash, int capacity) {
    return (capacity - 1) & spreadHash;
  }

  public void put(K key, V value) {
    int hash = spread(key == null ? 0 : key.hashCode());
    int index = indexFor(hash, table.length);
    Bin<K, V> bin = table[index];
    if (bin == null) {
      bin = new Bin<>();
      table[index] = bin;
    }
    for (Entry<K, V> entry : bin.entries) {
      if (entry.hash == hash && Objects.equals(entry.key, key)) {
        entry.value = value;
        return;
      }
    }
    bin.entries.add(new Entry<>(hash, key, value));
    size++;
    if (bin.entries.size() >= TREEIFY_THRESHOLD) {
      if (table.length < MIN_TREEIFY_CAPACITY) {
        resize();
      } else if (!bin.treeified) {
        bin.treeified = true;
        treeifyCount++;
      }
    }
    if (size > (int) (table.length * LOAD_FACTOR)) {
      resize();
    }
  }

  public int bucketIndexOf(K key) {
    return indexFor(spread(key == null ? 0 : key.hashCode()), table.length);
  }

  @SuppressWarnings("unchecked")
  private void resize() {
    int oldCapacity = table.length;
    int newCapacity = oldCapacity << 1;
    Bin<K, V>[] oldTable = table;
    Bin<K, V>[] newTable = (Bin<K, V>[]) new Bin[newCapacity];
    int stayed = 0;
    int moved = 0;
    for (int i = 0; i < oldCapacity; i++) {
      Bin<K, V> bin = oldTable[i];
      if (bin == null) {
        continue;
      }
      for (Entry<K, V> entry : bin.entries) {
        int index = indexFor(entry.hash, newCapacity);
        Bin<K, V> target = newTable[index];
        if (target == null) {
          target = new Bin<>();
          newTable[index] = target;
        }
        target.entries.add(entry);
        if (index == i) {
          stayed++;
        } else {
          moved++;
        }
      }
    }
    table = newTable;
    resizeCount++;
    lastResizeStayed = stayed;
    lastResizeMoved = moved;
  }

  public int capacity() {
    return table.length;
  }

  public int size() {
    return size;
  }

  public int resizeCount() {
    return resizeCount;
  }

  public int treeifyCount() {
    return treeifyCount;
  }

  public int lastResizeStayed() {
    return lastResizeStayed;
  }

  public int lastResizeMoved() {
    return lastResizeMoved;
  }

  public int largestBucketSize() {
    return Arrays.stream(table)
        .filter(Objects::nonNull)
        .mapToInt(bin -> bin.entries.size())
        .max()
        .orElse(0);
  }

  public List<BucketSnapshot> snapshot() {
    List<BucketSnapshot> buckets = new ArrayList<>();
    for (int i = 0; i < table.length; i++) {
      Bin<K, V> bin = table[i];
      if (bin != null && !bin.entries.isEmpty()) {
        List<String> keys = new ArrayList<>();
        for (Entry<K, V> entry : bin.entries) {
          keys.add(String.valueOf(entry.key));
        }
        buckets.add(new BucketSnapshot(i, bin.entries.size(), bin.treeified, keys));
      }
    }
    return buckets;
  }
}
