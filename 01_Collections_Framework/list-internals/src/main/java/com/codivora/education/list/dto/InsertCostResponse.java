package com.codivora.education.list.dto;

public record InsertCostResponse(
    int size, int index, int elementsShifted, String complexity, String note) {}
