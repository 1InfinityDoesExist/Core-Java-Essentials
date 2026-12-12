package com.codivora.education.breakage.dto;

public record BreakageResponse(
    String brokenLookup, String fixedLookup, boolean keyVanished, String note) {}
