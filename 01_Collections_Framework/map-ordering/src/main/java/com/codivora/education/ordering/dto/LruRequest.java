package com.codivora.education.ordering.dto;

import java.util.List;

public record LruRequest(int capacity, List<LruOperation> operations) {}
