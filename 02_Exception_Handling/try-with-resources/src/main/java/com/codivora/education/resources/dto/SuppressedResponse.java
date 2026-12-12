package com.codivora.education.resources.dto;

import java.util.List;

public record SuppressedResponse(
    String primaryException, List<String> suppressedExceptions, List<String> events, String note) {}
