package tn.iit.sales.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record LineRequest(@NotNull Long productId, @Positive int quantity) {}