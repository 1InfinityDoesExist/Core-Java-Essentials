package com.codivora.education.pipeline.dto;

import java.math.BigDecimal;

public record RevenueResponse(String category, long products, BigDecimal totalRevenue) {}
