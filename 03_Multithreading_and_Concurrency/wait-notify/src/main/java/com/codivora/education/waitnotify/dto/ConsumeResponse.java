package com.codivora.education.waitnotify.dto;

import java.util.List;

public record ConsumeResponse(
    String mechanism,
    int capacity,
    List<String> produced,
    List<String> consumed,
    boolean orderPreserved,
    String note) {}
