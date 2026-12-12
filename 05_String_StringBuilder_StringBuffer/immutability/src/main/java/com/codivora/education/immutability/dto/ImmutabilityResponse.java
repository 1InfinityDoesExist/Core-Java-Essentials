package com.codivora.education.immutability.dto;

public record ImmutabilityResponse(
    String original,
    String upperCase,
    String replaced,
    String concatenated,
    boolean originalUnchanged,
    boolean upperIsNewObject) {}
