package com.codivora.education.methods.controller;

import com.codivora.education.methods.service.CommonMethodsService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/methods")
public class CommonMethodsController {
  private final CommonMethodsService service;

  public CommonMethodsController(CommonMethodsService service) {
    this.service = service;
  }

  @GetMapping("/inspect")
  public Map<String, Object> inspect(
      @RequestParam(defaultValue = "Hello world from codivora") String text) {
    return service.inspect(text);
  }
}
