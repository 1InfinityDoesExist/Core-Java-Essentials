package com.codivora.education.compare.domain;

public record Employee(String name, String department, long salary, int age)
    implements Comparable<Employee> {
  @Override
  public int compareTo(Employee other) {
    return name.compareTo(other.name);
  }
}
