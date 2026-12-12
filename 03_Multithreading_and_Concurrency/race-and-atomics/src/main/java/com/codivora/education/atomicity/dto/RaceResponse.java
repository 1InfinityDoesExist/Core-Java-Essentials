package com.codivora.education.atomicity.dto;

public record RaceResponse(
    String strategy,
    int threads,
    int incrementsPerThread,
    long expected,
    long observed,
    long lostUpdates,
    String note) {}
