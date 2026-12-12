package com.codivora.education.textblocks.controller;

import com.codivora.education.textblocks.service.TextBlocksService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/textblocks")
public class TextBlocksController {
  private final TextBlocksService service;

  public TextBlocksController(TextBlocksService service) {
    this.service = service;
  }

  @GetMapping("/modern")
  public Map<String, Object> modern(@RequestParam(defaultValue = "Ravi") String name) {
    return service.modern(name);
  }
}
