package com.codivora.education.atomicity.dto;

public record CasLoopResponse(
    int threads,
    int depositsPerThread,
    long expectedTotal,
    long actualTotal,
    long casRetries,
    String note) {}
