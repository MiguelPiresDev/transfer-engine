package com.miguelpires.wallet.dto.request.account;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record CreateAccountRequest(@NotBlank(message = "Name required") String holderName,
                                   @DecimalMin(value = "100", message = "Inicial Balanced must be at least 100")
                                   BigDecimal initialBalance){}


