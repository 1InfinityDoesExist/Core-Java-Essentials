package com.codivora.education.list.dto;

import java.util.List;

public record GrowthResponse(
    int additions,
    int finalSize,
    int finalCapacity,
    int resizes,
    List<Integer> capacitySequence,
    String note) {}
