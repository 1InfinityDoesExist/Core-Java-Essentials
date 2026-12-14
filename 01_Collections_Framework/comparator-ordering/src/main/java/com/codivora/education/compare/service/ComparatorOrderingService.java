package com.codivora.education.compare.service;

import com.codivora.education.compare.domain.Employee;
import com.codivora.education.compare.dto.OverflowTrapResponse;
import com.codivora.education.compare.dto.SortedEmployeesResponse;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class ComparatorOrderingService {
  private record SortStrategy(Comparator<Employee> comparator, String note) {}

  private static final Map<String, SortStrategy> STRATEGIES =
      Map.of(
          "name",
          new SortStrategy(
              null, "sort(null) uses the class's natural order from Comparable.compareTo (by name)"),
          "salary-desc",
          new SortStrategy(
              Comparator.comparingLong(Employee::salary).reversed(),
              "Comparator.comparingLong(...).reversed() sorts by salary, highest first"),
          "department-then-salary",
          new SortStrategy(
              Comparator.comparing(Employee::department)
                  .thenComparing(Comparator.comparingLong(Employee::salary).reversed()),
              "comparing(department).thenComparing(salary desc) breaks ties within a department"),
          "age",
          new SortStrategy(
              Comparator.comparingInt(Employee::age),
              "comparingInt(age) sorts youngest first with no overflow risk"));

  public SortedEmployeesResponse sort(String by) {
    SortStrategy strategy =
        Optional.ofNullable(STRATEGIES.get(by))
            .orElseThrow(
                () ->
                    new IllegalArgumentException(
                        "by must be one of: name, salary-desc, department-then-salary, age"));
    List<Employee> employees = sampleEmployees();
    employees.sort(strategy.comparator());
    return new SortedEmployeesResponse(by, employees, strategy.note());
  }

  public OverflowTrapResponse overflowTrap() {
    List<Integer> values =
        new ArrayList<>(List.of(Integer.MAX_VALUE, Integer.MIN_VALUE, 0, -1, 1, 100));
    List<Integer> bySubtraction = new ArrayList<>(values);
    bySubtraction.sort((a, b) -> a - b);
    List<Integer> byIntegerCompare = new ArrayList<>(values);
    byIntegerCompare.sort(Integer::compare);
    List<Integer> correct = new ArrayList<>(values);
    correct.sort(Integer::compare);
    return new OverflowTrapResponse(
        values,
        bySubtraction,
        byIntegerCompare,
        bySubtraction.equals(correct),
        "(a - b) overflows when the gap exceeds Integer.MAX_VALUE, wrapping the sign and corrupting "
            + "the order; Integer.compare branches instead of subtracting and can never overflow");
  }

  private static List<Employee> sampleEmployees() {
    List<Employee> employees = new ArrayList<>();
    employees.add(new Employee("Aarav", "Engineering", 180000, 34));
    employees.add(new Employee("Bhavna", "Engineering", 210000, 41));
    employees.add(new Employee("Chirag", "Sales", 120000, 29));
    employees.add(new Employee("Divya", "Sales", 155000, 38));
    employees.add(new Employee("Esha", "Finance", 165000, 45));
    return employees;
  }
}
