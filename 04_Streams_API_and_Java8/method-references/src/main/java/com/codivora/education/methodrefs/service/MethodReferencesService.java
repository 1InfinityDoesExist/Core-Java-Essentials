package com.codivora.education.methodrefs.service;

import com.codivora.education.methodrefs.domain.Customer;
import com.codivora.education.methodrefs.domain.Greeter;
import java.util.List;
import java.util.stream.Stream;
import org.springframework.stereotype.Service;

@Service
public class MethodReferencesService {
  private static final List<String> NAMES = List.of("ravi", "anita", "john");

  public int staticReference() {
    return Stream.of("10", "20", "30").mapToInt(Integer::parseInt).sum();
  }

  public List<String> unboundReference() {
    return NAMES.stream().map(String::toUpperCase).toList();
  }

  public List<String> boundReference() {
    Greeter greeter = new Greeter("Namaste");
    return NAMES.stream().map(greeter::greet).toList();
  }

  public List<Customer> constructorReference() {
    return NAMES.stream().map(Customer::new).toList();
  }
}
