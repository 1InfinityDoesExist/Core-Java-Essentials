package com.codivora.education.waitnotify.dto;

import java.util.List;

public record ProduceRequest(int capacity, List<String> items) {}
