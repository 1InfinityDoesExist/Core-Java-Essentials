package com.codivora.education.capacity.dto;

import java.util.List;

public record GrowthResponse(int startCapacity, List<String> growthEvents, int finalCapacity) {}
