package com.example.employee.dto;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
public record EmployeeResponse(@Schema(example="1") Long id, String name, String email, String department, BigDecimal salary) {}
