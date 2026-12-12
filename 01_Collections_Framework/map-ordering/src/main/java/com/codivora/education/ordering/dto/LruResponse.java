package com.codivora.education.ordering.dto;

import java.util.List;

public record LruResponse(
    int capacity, List<String> orderLeastToMostRecent, List<String> evicted, String note) {}
