package com.codivora.education.executors.dto;

public record FillOrderResponse(
    int corePoolSize,
    int maxPoolSize,
    int queueCapacity,
    int submitted,
    int accepted,
    int rejected,
    String note) {}
