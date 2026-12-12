package com.codivora.education.optional.dto;

public record BenchmarkResponse(
    int iterations,
    long throwTotalNanos,
    long optionalTotalNanos,
    double throwAvgNanos,
    double optionalAvgNanos,
    double slowdownFactor,
    String note) {}
