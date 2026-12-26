package tn.iit.sales.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record InvoiceRequest(@NotNull Long clientId, @NotNull Long currencyId,
                             @NotEmpty List<@Valid LineRequest> lines) {}