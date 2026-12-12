package com.codivora.education.hashmap.dto;

import com.codivora.education.hashmap.domain.BucketSnapshot;
import java.util.List;

public record TreeifyResponse(
    int inserted,
    int capacity,
    int resizes,
    int treeifiedBins,
    List<BucketSnapshot> buckets,
    String note) {}
