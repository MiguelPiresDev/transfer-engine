package com.miguelpires.wallet.dto.request.account;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record CreateAccountRequest( @NotBlank(message = "Name required") String holderName,
                                    @NotNull(message = "Initial balance required")
                                    @Positive(message = "Initial balance must be positive")
                                    BigDecimal initialBalance){}


