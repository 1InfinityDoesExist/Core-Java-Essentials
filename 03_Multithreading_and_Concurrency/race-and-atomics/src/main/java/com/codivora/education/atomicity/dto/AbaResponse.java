package com.codivora.education.atomicity.dto;

public record AbaResponse(boolean plainCasSucceeded, boolean stampedCasSucceeded, String note) {}
