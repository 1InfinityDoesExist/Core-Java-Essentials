package com.codivora.education.optionalapi.dto;

import java.util.List;

public record OrElseResponse(
    String id, boolean present, String viaOrElse, String viaOrElseGet, List<String> sideEffects) {}
