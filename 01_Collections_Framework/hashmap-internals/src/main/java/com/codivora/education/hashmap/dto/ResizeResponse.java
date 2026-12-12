package com.codivora.education.hashmap.dto;

import java.util.List;

public record ResizeResponse(
    int additions,
    int finalCapacity,
    int resizes,
    List<Integer> capacitySequence,
    int lastResizeStayed,
    int lastResizeMoved,
    String note) {}
