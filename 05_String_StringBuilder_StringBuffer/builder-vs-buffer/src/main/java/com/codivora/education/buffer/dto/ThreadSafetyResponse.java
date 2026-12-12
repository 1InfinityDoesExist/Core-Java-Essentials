package com.codivora.education.buffer.dto;

public record ThreadSafetyResponse(
    int expectedLength, int stringBufferLength, int stringBuilderLength, String note) {}
