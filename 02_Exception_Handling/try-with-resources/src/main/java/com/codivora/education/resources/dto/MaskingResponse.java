package com.codivora.education.resources.dto;

public record MaskingResponse(
    String originalException, String seenByCaller, boolean originalLost, String note) {}
