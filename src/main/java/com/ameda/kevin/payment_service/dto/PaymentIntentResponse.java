package com.ameda.kevin.payment_service.dto;

/**
 * Author: kev.Ameda
 */
public record PaymentIntentResponse(String id,
                                    String clientSecret,
                                    Long amount,
                                    String currency,
                                    String status) {
}
