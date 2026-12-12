package com.codivora.education.queue.dto;

import java.util.List;

public record TopKResponse(
    int k,
    List<Integer> topKDescending,
    List<Integer> heapIterationOrder,
    List<Integer> ascendingByPolling,
    String note) {}
