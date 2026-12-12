package com.codivora.education.buffer.dto;

public record PerfResponse(
    int appends, long stringBufferMillis, long stringBuilderMillis, String note) {}
