package com.codivora.education.coordinators.dto;

public record SemaphoreResponse(
    int permits, int workers, int maxConcurrentObserved, boolean limitRespected, String note) {}
