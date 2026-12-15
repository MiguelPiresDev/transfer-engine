package com.miguelpires.wallet.dto.request.transaction;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.UUID;

public record CreateTransactionRequest(@NotNull(message = "Source account required") UUID sourceId,
                                       @NotNull(message = "Target account required") UUID targetId,
                                       @NotNull(message = "Amount needed") @Positive(message = "Amount value must be positive")
                                       BigDecimal amount,
                                       String desc) {
}
