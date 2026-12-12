package com.codivora.education.hashmap.domain;

import java.util.List;

public record BucketSnapshot(int index, int count, boolean treeified, List<String> keys) {}
