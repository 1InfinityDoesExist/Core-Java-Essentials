package com.codivora.education.locks.dto;

public record TryLockResponse(
    boolean acquiredWhenFree, boolean acquiredWhenHeld, long contendedWaitMillis, String note) {}
