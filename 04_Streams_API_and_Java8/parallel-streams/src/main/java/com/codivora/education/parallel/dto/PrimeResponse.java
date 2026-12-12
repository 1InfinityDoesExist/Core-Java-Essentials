package com.codivora.education.parallel.dto;

public record PrimeResponse(
    int limit,
    long primesSequential,
    long primesParallel,
    long sequentialMillis,
    long parallelMillis) {}
