package com.codivora.education.hierarchy.dto;

public record DecisionResponse(
    String situation, String recommendation, String baseClass, String reason) {}
