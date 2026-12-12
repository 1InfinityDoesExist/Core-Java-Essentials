package com.codivora.education.ordering.dto;

import java.util.List;

public record OrderResponse(
    List<String> linkedHashMapOrder, List<String> hashMapOrder, String note) {}
