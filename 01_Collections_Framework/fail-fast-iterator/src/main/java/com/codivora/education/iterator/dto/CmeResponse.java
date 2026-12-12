package com.codivora.education.iterator.dto;

import java.util.List;

public record CmeResponse(
    boolean threwException,
    String exceptionType,
    List<String> input,
    String toRemove,
    String note) {}
