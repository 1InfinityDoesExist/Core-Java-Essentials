package com.codivora.education.flatmap.domain;

import java.util.List;

public record Order(String id, List<LineItem> items) {}
