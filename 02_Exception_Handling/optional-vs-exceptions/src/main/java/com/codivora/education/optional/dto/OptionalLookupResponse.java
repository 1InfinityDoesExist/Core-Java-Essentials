package com.codivora.education.optional.dto;

import com.codivora.education.optional.domain.User;

public record OptionalLookupResponse(String id, boolean found, User user, String note) {}
