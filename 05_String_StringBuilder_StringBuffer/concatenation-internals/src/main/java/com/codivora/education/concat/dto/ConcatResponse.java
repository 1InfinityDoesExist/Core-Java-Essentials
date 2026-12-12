package com.codivora.education.concat.dto;

public record ConcatResponse(
    int iterations,
    int plusLength,
    int builderLength,
    long plusMillis,
    long builderMillis,
    String note) {}
