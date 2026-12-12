package com.codivora.education.concurrent.dto;

public record LostUpdatesResponse(
    int threads,
    int incrementsPerThread,
    int expected,
    int compoundGetThenPutObserved,
    int atomicMergeObserved,
    int lostUpdates,
    String note) {}
