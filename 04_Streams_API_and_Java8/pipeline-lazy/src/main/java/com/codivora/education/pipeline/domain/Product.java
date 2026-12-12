package com.codivora.education.pipeline.domain;

import java.math.BigDecimal;

public record Product(String name, String category, BigDecimal price, int unitsSold) {}
