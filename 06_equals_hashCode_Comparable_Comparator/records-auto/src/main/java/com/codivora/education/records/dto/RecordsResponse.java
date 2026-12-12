package com.codivora.education.records.dto;

public record RecordsResponse(
    boolean equalsHolds,
    boolean hashCodesAgree,
    String toStringValue,
    String mapLookup,
    String note) {}
