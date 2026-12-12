package com.codivora.education.chooser.dto;

public record ChooserRequest(
    String shape, String ordering, boolean threadSafe, boolean priority, String accessPattern) {}
