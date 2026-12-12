package com.codivora.education.list.controller;

import com.codivora.education.list.dto.AccessResponse;
import com.codivora.education.list.dto.GrowthResponse;
import com.codivora.education.list.dto.InsertCostResponse;
import com.codivora.education.list.service.ListInternalsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/lists")
public class ListInternalsController {
  private final ListInternalsService service;

  public ListInternalsController(ListInternalsService service) {
    this.service = service;
  }

  @GetMapping("/arraylist/growth")
  public GrowthResponse growth(@RequestParam(defaultValue = "100") int additions) {
    return service.arrayListGrowth(additions);
  }

  @GetMapping("/arraylist/insert-cost")
  public InsertCostResponse insertCost(
      @RequestParam(defaultValue = "1000") int size, @RequestParam(defaultValue = "0") int index) {
    return service.insertCost(size, index);
  }

  @GetMapping("/access")
  public AccessResponse access(
      @RequestParam(defaultValue = "1000") int size,
      @RequestParam(defaultValue = "999") int index) {
    return service.randomAccess(size, index);
  }
}
