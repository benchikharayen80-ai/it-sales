package tn.iit.sales.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record ProductDto(Long id, @NotBlank String name,
                         @NotNull @Positive BigDecimal price, @PositiveOrZero int stockQuantity,
                         @NotNull Long categoryId, String categoryName) {}