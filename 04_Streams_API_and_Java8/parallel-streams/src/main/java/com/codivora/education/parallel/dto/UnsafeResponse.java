package com.codivora.education.parallel.dto;

public record UnsafeResponse(int expected, int racyCount, long safeCount, String note) {}
