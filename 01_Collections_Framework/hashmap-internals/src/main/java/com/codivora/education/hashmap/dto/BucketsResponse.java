package com.codivora.education.hashmap.dto;

import com.codivora.education.hashmap.domain.BucketSnapshot;
import java.util.List;

public record BucketsResponse(
    int capacity,
    int size,
    int resizes,
    List<KeyPlacement> placements,
    List<BucketSnapshot> buckets,
    String note) {}
