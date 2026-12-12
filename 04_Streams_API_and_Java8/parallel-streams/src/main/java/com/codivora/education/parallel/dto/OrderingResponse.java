package com.codivora.education.parallel.dto;

import java.util.List;

public record OrderingResponse(List<Integer> forEachUnordered, List<Integer> forEachOrdered) {}
