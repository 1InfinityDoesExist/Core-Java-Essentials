package com.codivora.education.flatmap.domain;

import java.math.BigDecimal;

public record LineItem(String sku, int quantity, BigDecimal unitPrice) {}
