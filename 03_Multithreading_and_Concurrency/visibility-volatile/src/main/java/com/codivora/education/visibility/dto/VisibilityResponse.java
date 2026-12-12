package com.codivora.education.visibility.dto;

public record VisibilityResponse(
    String flagType, boolean workerSawSignal, long elapsedMillis, long iterations, String note) {}
