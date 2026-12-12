package com.codivora.education.setsemantics.dto;

public record SetSemanticsResponse(
    boolean equalsSaysDifferent,
    int compareToResult,
    int hashSetSize,
    int treeSetSize,
    String note) {}
