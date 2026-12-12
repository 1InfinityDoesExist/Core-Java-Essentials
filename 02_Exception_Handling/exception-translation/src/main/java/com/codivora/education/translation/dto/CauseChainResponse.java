package com.codivora.education.translation.dto;

import java.util.List;

public record CauseChainResponse(
    String topException,
    List<String> causeChain,
    int chainDepth,
    boolean causePreserved,
    String note) {}
