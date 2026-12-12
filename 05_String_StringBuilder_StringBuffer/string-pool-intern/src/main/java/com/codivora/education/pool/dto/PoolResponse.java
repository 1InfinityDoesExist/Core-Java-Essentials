package com.codivora.education.pool.dto;

public record PoolResponse(
    boolean twoLiteralsSameReference,
    boolean newStringSameReference,
    boolean internedSameReference,
    boolean contentEquals,
    String note) {}
