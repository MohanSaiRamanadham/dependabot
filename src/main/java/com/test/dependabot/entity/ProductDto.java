package com.test.dependabot.entity;


import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ProductDto(
        @NotBlank @Size(max = 120) String name,
        @NotNull @DecimalMin(value = "0.00", inclusive = true) BigDecimal price
) {}