package com.codivora.education.compare.dto;

import com.codivora.education.compare.domain.Employee;
import java.util.List;

public record SortedEmployeesResponse(String orderedBy, List<Employee> result, String note) {}
