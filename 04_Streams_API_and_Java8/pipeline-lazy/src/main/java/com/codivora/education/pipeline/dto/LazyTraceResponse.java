package com.codivora.education.pipeline.dto;

import java.util.List;

public record LazyTraceResponse(String result, List<String> steps) {}
