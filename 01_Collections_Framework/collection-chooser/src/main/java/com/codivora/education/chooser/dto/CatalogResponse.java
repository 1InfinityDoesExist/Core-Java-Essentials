package com.codivora.education.chooser.dto;

import java.util.List;

public record CatalogResponse(List<CollectionProfile> collections, String note) {}
