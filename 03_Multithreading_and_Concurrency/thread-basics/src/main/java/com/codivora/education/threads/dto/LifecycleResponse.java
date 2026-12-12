package com.codivora.education.threads.dto;

import java.util.List;

public record LifecycleResponse(List<String> observedStates, String note) {}
