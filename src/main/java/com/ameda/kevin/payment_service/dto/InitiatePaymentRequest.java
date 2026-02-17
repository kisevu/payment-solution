package com.ameda.kevin.payment_service.dto;

import jakarta.validation.constraints.*;

/**
 * Author: kev.Ameda
 */
public record InitiatePaymentRequest(@NotBlank @NotNull Long amount,
                                     @NotNull String currency,
                                     @NotBlank String description) {
}
