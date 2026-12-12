package com.codivora.education.naturalorder.dto;

import java.util.List;

public record OrderingResponse(
    List<String> sorted, List<String> treeSetOrder, int binarySearchIndex, String note) {}
