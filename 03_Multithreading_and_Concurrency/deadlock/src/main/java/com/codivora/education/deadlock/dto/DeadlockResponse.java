package com.codivora.education.deadlock.dto;

import java.util.List;

public record DeadlockResponse(
    boolean deadlockDetected,
    List<String> involvedThreads,
    boolean resolvedByInterrupt,
    String note) {}
