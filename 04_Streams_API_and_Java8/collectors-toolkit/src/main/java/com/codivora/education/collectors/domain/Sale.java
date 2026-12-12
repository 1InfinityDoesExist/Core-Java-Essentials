package com.codivora.education.collectors.domain;

import java.math.BigDecimal;

public record Sale(
    String product, String category, String region, BigDecimal amount, int quantity) {}
