package com.codivora.education.locks.dto;

import java.util.List;

public record ReentrancyResponse(List<Integer> holdCounts, String note) {}
