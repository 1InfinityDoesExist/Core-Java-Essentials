package com.codivora.education.custom.dto;

import java.math.BigDecimal;

public record TransferResponse(
    String from, String to, BigDecimal amount, BigDecimal fromBalance, BigDecimal toBalance) {}
