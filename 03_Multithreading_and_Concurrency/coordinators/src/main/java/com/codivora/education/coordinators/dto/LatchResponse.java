package com.codivora.education.coordinators.dto;

public record LatchResponse(
    int workers, int completedBeforeMainProceeded, long elapsedMillis, String note) {}
