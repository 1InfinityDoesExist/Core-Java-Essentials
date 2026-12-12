package com.codivora.education.hashmap.dto;

import java.util.List;

public record SpreadResponse(
    String key,
    int keyHashCode,
    String hashHex,
    int spread,
    String spreadHex,
    List<CapacityIndex> indexByCapacity,
    String note) {}
