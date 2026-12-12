package com.codivora.education.locks.dto;

public record TransferLoadRequest(int threads, int transfersPerThread, long amount) {}
