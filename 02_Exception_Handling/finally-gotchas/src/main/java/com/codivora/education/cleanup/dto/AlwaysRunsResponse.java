package com.codivora.education.cleanup.dto;

import java.util.List;

public record AlwaysRunsResponse(List<String> trace, String note) {}
