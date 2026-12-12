package com.codivora.education.hierarchy.dto;

import java.util.List;

public record TreeResponse(
    List<String> error, List<String> checked, List<String> unchecked, String note) {}
