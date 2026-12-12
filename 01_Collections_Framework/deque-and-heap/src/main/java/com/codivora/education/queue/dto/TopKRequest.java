package com.codivora.education.queue.dto;

import java.util.List;

public record TopKRequest(List<Integer> values, int k) {}
