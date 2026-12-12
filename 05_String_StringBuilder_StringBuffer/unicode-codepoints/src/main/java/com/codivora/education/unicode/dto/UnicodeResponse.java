package com.codivora.education.unicode.dto;

import java.util.List;

public record UnicodeResponse(
    String text, int charLength, long codePointCount, List<Integer> codePoints, String note) {}
