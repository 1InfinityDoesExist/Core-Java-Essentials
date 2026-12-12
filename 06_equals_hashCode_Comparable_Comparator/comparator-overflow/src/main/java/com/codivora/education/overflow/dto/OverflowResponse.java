package com.codivora.education.overflow.dto;

import java.util.List;

public record OverflowResponse(
    List<Long> input,
    List<Long> brokenOrder,
    List<Long> correctOrder,
    boolean brokenIsWrong,
    String note) {}
