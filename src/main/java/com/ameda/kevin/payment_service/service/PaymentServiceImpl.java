package com.ameda.kevin.payment_service.service;

import com.ameda.kevin.payment_service.dto.InitiatePaymentRequest;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Author: kev.Ameda
 */
@Service
@Slf4j
public class PaymentServiceImpl implements PaymentService{


    @Override
    public PaymentIntent initiatePayment(InitiatePaymentRequest request)  throws Exception{
        PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
                .setAmount(request.amount())
                .setCurrency(request.currency())
                .setDescription(request.description())
                .setAutomaticPaymentMethods(
                        PaymentIntentCreateParams.AutomaticPaymentMethods.builder()
                                .setEnabled(true)
                                .build()
                )
                .build();
        return PaymentIntent.create(params);
    }
}
