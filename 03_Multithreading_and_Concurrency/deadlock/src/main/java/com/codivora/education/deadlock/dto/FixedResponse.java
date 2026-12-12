package com.codivora.education.deadlock.dto;

public record FixedResponse(
    boolean deadlockDetected, boolean bothTransfersCompleted, String note) {}
