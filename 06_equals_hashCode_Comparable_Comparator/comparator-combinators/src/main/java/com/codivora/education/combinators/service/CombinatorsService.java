package com.codivora.education.combinators.service;

import com.codivora.education.combinators.domain.Employee;
import java.util.Comparator;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CombinatorsService {
  private static final List<Employee> EMPLOYEES =
      List.of(
          new Employee("Ravi", "platform", 180000),
          new Employee("Anita", "platform", 210000),
          new Employee("John", "growth", 150000),
          new Employee("Meera", "growth", 210000),
          new Employee("Sara", "platform", 180000));

  public List<String> byDepartmentThenSalaryThenName() {
    Comparator<Employee> order =
        Comparator.comparing(Employee::department)
            .thenComparing(Comparator.comparingInt(Employee::salary).reversed())
            .thenComparing(Employee::name);
    return EMPLOYEES.stream().sorted(order).map(this::describe).toList();
  }

  public List<String> bySalaryDescending() {
    return EMPLOYEES.stream()
        .sorted(Comparator.comparingInt(Employee::salary).reversed())
        .map(this::describe)
        .toList();
  }

  public List<String> byNameNaturally() {
    return EMPLOYEES.stream()
        .sorted(Comparator.comparing(Employee::name))
        .map(this::describe)
        .toList();
  }

  private String describe(Employee employee) {
    return employee.department() + " / " + employee.name() + " / " + employee.salary();
  }
}
