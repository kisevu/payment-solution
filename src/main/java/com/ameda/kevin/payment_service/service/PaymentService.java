package com.ameda.kevin.payment_service.service;

import com.ameda.kevin.payment_service.dto.InitiatePaymentRequest;
import com.stripe.model.PaymentIntent;

/**
 * Author: kev.Ameda
 */
public interface PaymentService {
    PaymentIntent initiatePayment(InitiatePaymentRequest request) throws Exception;
}
