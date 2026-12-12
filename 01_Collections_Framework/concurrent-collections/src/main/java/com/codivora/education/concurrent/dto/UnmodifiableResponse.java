package com.codivora.education.concurrent.dto;

import java.util.List;

public record UnmodifiableResponse(
    String operation,
    boolean threwException,
    String exceptionType,
    List<String> snapshot,
    String note) {}
