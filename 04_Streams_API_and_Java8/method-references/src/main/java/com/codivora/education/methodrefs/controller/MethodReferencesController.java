package com.codivora.education.methodrefs.controller;

import com.codivora.education.methodrefs.domain.Customer;
import com.codivora.education.methodrefs.service.MethodReferencesService;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/methodrefs")
public class MethodReferencesController {
  private final MethodReferencesService service;

  public MethodReferencesController(MethodReferencesService service) {
    this.service = service;
  }

  @GetMapping("/static")
  public Map<String, Integer> staticReference() {
    return Map.of("sum", service.staticReference());
  }

  @GetMapping("/unbound")
  public List<String> unbound() {
    return service.unboundReference();
  }

  @GetMapping("/bound")
  public List<String> bound() {
    return service.boundReference();
  }

  @GetMapping("/constructor")
  public List<Customer> constructor() {
    return service.constructorReference();
  }
}
