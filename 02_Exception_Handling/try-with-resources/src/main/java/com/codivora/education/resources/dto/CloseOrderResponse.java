package com.codivora.education.resources.dto;

import java.util.List;

public record CloseOrderResponse(List<String> events, String note) {}
