package com.codivora.education.executors.dto;

import java.util.List;

public record SquareResponse(List<Integer> inputs, List<Integer> results, String note) {}
