package com.codivora.education.iterator.dto;

import java.util.List;

public record FixResponse(
    String technique, List<String> input, String toRemove, List<String> result, String note) {}
