package com.example.employee.dto;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
public record EmployeeRequest(
    @NotBlank @Size(max=255) @Schema(example="John Smith") String name,
    @NotBlank @Email @Size(max=255) @Schema(example="john@example.com") String email,
    @NotBlank @Size(max=255) @Schema(example="IT") String department,
    @NotNull @PositiveOrZero @Digits(integer=12, fraction=2) @Schema(example="85000.00") BigDecimal salary
) {}
