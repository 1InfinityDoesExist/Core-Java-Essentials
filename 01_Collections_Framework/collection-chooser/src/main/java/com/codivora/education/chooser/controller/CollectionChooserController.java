package com.codivora.education.chooser.controller;

import com.codivora.education.chooser.dto.CatalogResponse;
import com.codivora.education.chooser.dto.ChooserRequest;
import com.codivora.education.chooser.dto.ChooserResponse;
import com.codivora.education.chooser.service.CollectionChooserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/choose")
public class CollectionChooserController {
  private final CollectionChooserService service;

  public CollectionChooserController(CollectionChooserService service) {
    this.service = service;
  }

  @PostMapping
  public ChooserResponse choose(@RequestBody ChooserRequest request) {
    return service.choose(request);
  }

  @GetMapping("/catalog")
  public CatalogResponse catalog() {
    return service.catalog();
  }
}
