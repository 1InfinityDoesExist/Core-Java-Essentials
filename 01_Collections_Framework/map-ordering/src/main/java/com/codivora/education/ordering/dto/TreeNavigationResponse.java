package com.codivora.education.ordering.dto;

import java.util.List;

public record TreeNavigationResponse(
    int query,
    Integer floorKey,
    Integer ceilingKey,
    Integer lowerKey,
    Integer higherKey,
    Integer firstKey,
    Integer lastKey,
    List<Integer> strictlyBefore,
    List<Integer> fromQueryOnward,
    String note) {}
