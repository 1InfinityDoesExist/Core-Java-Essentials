package com.codivora.education.queue.dto;

import java.util.List;

public record OrderTraceResponse(
    String structure, List<String> inputOrder, List<String> outputOrder, String note) {}
