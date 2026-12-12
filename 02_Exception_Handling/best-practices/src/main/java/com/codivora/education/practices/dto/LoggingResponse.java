package com.codivora.education.practices.dto;

import java.util.List;

public record LoggingResponse(
    String strategy, int logEntryCount, List<String> logEntries, String note) {}
