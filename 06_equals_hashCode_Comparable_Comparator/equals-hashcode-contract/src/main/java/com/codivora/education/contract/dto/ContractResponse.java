package com.codivora.education.contract.dto;

public record ContractResponse(
    boolean equalsHolds,
    boolean hashCodesAgree,
    int setSizeAfterDuplicate,
    String mapLookup,
    String note) {}
