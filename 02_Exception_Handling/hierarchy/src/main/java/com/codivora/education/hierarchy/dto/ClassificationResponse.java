package com.codivora.education.hierarchy.dto;

public record ClassificationResponse(
    String type, String category, boolean compilerEnforced, boolean shouldCatch, String advice) {}
