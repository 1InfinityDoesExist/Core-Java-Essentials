package com.codivora.education.locks.dto;

public record SynchronizedTransferResponse(
    int threads,
    int transfersPerThread,
    long initialTotal,
    long finalTotal,
    boolean conserved,
    String note) {}
