package com.codivora.education.compare.dto;

import java.util.List;

public record OverflowTrapResponse(
    List<Integer> values,
    List<Integer> bySubtraction,
    List<Integer> byIntegerCompare,
    boolean subtractionOrderCorrect,
    String note) {}
