package com.codivora.education.executors.dto;

import java.math.BigDecimal;
import java.util.List;

public record PipelineResponse(
    BigDecimal price,
    BigDecimal tax,
    BigDecimal total,
    String receipt,
    List<String> steps,
    String note) {}
