package tn.iit.sales.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record CurrencyDto(Long id, @NotBlank @Size(min = 3, max = 3) String code,
                          @NotNull @Positive BigDecimal rateToBase) {}