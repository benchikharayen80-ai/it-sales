package tn.iit.sales.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import tn.iit.sales.entities.PaymentMethod;

import java.math.BigDecimal;

public record PaymentRequest(@NotNull Long invoiceId, @NotNull Long currencyId,
                             @NotNull @Positive BigDecimal amount, @NotNull PaymentMethod method) {}