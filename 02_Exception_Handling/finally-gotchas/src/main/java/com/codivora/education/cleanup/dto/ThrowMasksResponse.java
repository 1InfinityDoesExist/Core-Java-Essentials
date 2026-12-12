package com.codivora.education.cleanup.dto;

public record ThrowMasksResponse(
    String originalException, String seenByCaller, boolean originalLost, String note) {}
