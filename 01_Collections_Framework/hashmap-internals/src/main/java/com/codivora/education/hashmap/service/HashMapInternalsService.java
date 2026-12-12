package com.codivora.education.hashmap.service;

import com.codivora.education.hashmap.domain.ConstantHashKey;
import com.codivora.education.hashmap.domain.MutablePoint;
import com.codivora.education.hashmap.domain.TeachingHashMap;
import com.codivora.education.hashmap.dto.BucketsResponse;
import com.codivora.education.hashmap.dto.CapacityIndex;
import com.codivora.education.hashmap.dto.ConstantHashResponse;
import com.codivora.education.hashmap.dto.KeyPlacement;
import com.codivora.education.hashmap.dto.MutableKeyResponse;
import com.codivora.education.hashmap.dto.ResizeResponse;
import com.codivora.education.hashmap.dto.SpreadResponse;
import com.codivora.education.hashmap.dto.TreeifyResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import org.springframework.stereotype.Service;

@Service
public class HashMapInternalsService {
  private static final List<Integer> CAPACITIES = List.of(16, 32, 64, 128);

  public SpreadResponse spread(String key) {
    int hashCode = key.hashCode();
    int spread = TeachingHashMap.spread(hashCode);
    List<CapacityIndex> indexes =
        CAPACITIES.stream()
            .map(
                capacity -> new CapacityIndex(capacity, TeachingHashMap.indexFor(spread, capacity)))
            .collect(Collectors.toList());
    return new SpreadResponse(
        key,
        hashCode,
        toHex(hashCode),
        spread,
        toHex(spread),
        indexes,
        "spread mixes the high 16 bits down (h ^ h >>> 16) so the low-bit mask uses them; "
            + "index = (capacity - 1) & spread works only because capacity is a power of two");
  }

  public BucketsResponse buckets(List<String> keys) {
    TeachingHashMap<String, Integer> map = new TeachingHashMap<>();
    List<KeyPlacement> placements = new ArrayList<>();
    int value = 0;
    for (String key : keys) {
      int hashCode = key.hashCode();
      int spread = TeachingHashMap.spread(hashCode);
      map.put(key, value++);
      placements.add(new KeyPlacement(key, hashCode, spread, map.bucketIndexOf(key)));
    }
    return new BucketsResponse(
        map.capacity(),
        map.size(),
        map.resizeCount(),
        placements,
        map.snapshot(),
        "keys sharing a bucket index collide and chain together; buckets past 8 entries "
            + "treeify once the table reaches 64");
  }

  public TreeifyResponse treeify(int count) {
    if (count < 0 || count > 100_000) {
      throw new IllegalArgumentException("count must be between 0 and 100000");
    }
    TeachingHashMap<ConstantHashKey, Integer> map = new TeachingHashMap<>();
    IntStream.range(0, count).forEach(i -> map.put(new ConstantHashKey(i), i));
    return new TreeifyResponse(
        count,
        map.capacity(),
        map.resizeCount(),
        map.treeifyCount(),
        map.snapshot(),
        "every key shares hashCode 1, so all pile into one bucket; the table first resizes to "
            + "the min-treeify capacity of 64, then that bucket treeifies into a red-black bin");
  }

  public ResizeResponse resize(int additions) {
    if (additions < 0 || additions > 1_000_000) {
      throw new IllegalArgumentException("additions must be between 0 and 1000000");
    }
    TeachingHashMap<Integer, Integer> map = new TeachingHashMap<>();
    List<Integer> capacitySequence = new ArrayList<>();
    int previousCapacity = -1;
    for (int i = 0; i < additions; i++) {
      map.put(i * 2_000_003, i);
      if (map.capacity() != previousCapacity) {
        capacitySequence.add(map.capacity());
        previousCapacity = map.capacity();
      }
    }
    return new ResizeResponse(
        additions,
        map.capacity(),
        map.resizeCount(),
        capacitySequence,
        map.lastResizeStayed(),
        map.lastResizeMoved(),
        "resize doubles the table; each entry either stays at its index or moves to index + "
            + "oldCapacity based on one bit (hash & oldCapacity)");
  }

  public ConstantHashResponse constantHash(int count) {
    if (count < 1 || count > 100_000) {
      throw new IllegalArgumentException("count must be between 1 and 100000");
    }
    TeachingHashMap<String, Integer> wellSpread = new TeachingHashMap<>();
    IntStream.range(0, count).forEach(i -> wellSpread.put("key-" + i, i));
    TeachingHashMap<ConstantHashKey, Integer> constant = new TeachingHashMap<>();
    IntStream.range(0, count).forEach(i -> constant.put(new ConstantHashKey(i), i));
    return new ConstantHashResponse(
        count,
        wellSpread.largestBucketSize(),
        constant.largestBucketSize(),
        constant.treeifyCount() > 0,
        "a good hashCode spreads keys so the largest bucket stays tiny; a constant hashCode "
            + "funnels every key into one bucket, turning O(1) lookups into O(n) / O(log n)");
  }

  public MutableKeyResponse mutableKey() {
    Map<MutablePoint, String> map = new HashMap<>();
    MutablePoint key = new MutablePoint(1, 2);
    map.put(key, "warehouse-A");
    String before = map.get(key);
    String storedUnder = key.toString();
    key.moveTo(9, 9);
    String after = map.get(key);
    boolean contains = map.containsKey(key);
    return new MutableKeyResponse(
        storedUnder,
        "warehouse-A",
        before,
        key.toString(),
        after,
        contains,
        "mutating a live key changes its hashCode, so it now hashes to a different bucket than "
            + "where it physically sits; the entry is stranded and lookups return null");
  }

  private static String toHex(int value) {
    return "0x" + Integer.toHexString(value);
  }
}
