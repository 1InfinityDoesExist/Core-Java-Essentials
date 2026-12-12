package com.codivora.education.threads.dto;

public record RunVsStartResponse(
    String callerThread,
    String runExecutedOn,
    String startExecutedOn,
    boolean startUsedNewThread,
    String note) {}
