package com.codivora.education.hashmap.dto;

public record MutableKeyResponse(
    String storedUnder,
    String value,
    String lookupBeforeMutation,
    String mutatedTo,
    String lookupAfterMutation,
    boolean containsAfterMutation,
    String note) {}
