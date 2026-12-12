package com.codivora.education.hashmap.dto;

public record ConstantHashResponse(
    int count,
    int wellSpreadLargestBucket,
    int constantHashLargestBucket,
    boolean constantBucketTreeified,
    String note) {}
