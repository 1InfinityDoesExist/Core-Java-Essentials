package com.codivora.education.atomicity.dto;

public record CasLoopRequest(int threads, int depositsPerThread, long amount) {}
