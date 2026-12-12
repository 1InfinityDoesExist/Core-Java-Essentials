package com.codivora.education.broken.dto;

public record BrokenEqualsResponse(
    boolean ciEqualsString,
    boolean stringEqualsCi,
    boolean symmetryHolds,
    boolean colorEqualsPoint,
    boolean pointEqualsOtherColor,
    boolean twoColorsEqual,
    boolean transitivityHolds,
    String note) {}
