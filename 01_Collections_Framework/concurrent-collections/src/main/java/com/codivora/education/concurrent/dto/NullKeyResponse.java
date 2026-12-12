package com.codivora.education.concurrent.dto;

public record NullKeyResponse(
    boolean hashMapAllowsNullKey, String concurrentHashMapResult, String note) {}
