package com.ameda.kevin.payment_service.controller;

import com.ameda.kevin.payment_service.dto.InitiatePaymentRequest;
import com.ameda.kevin.payment_service.dto.PaymentIntentResponse;
import com.ameda.kevin.payment_service.service.PaymentService;
import com.stripe.model.PaymentIntent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Author: kev.Ameda
 */
@RestController
@RequestMapping("/api/payments")
@Slf4j
public class PaymentResource {

    private final PaymentService paymentService;

    public PaymentResource(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/create")
    public ResponseEntity<PaymentIntentResponse> initiatePayment(@RequestBody InitiatePaymentRequest request){
        try{
            PaymentIntent intent = paymentService.initiatePayment(request);
            PaymentIntentResponse response = new PaymentIntentResponse(
                    intent.getId(),
                    intent.getClientSecret(),
                    intent.getAmount(),
                    intent.getCurrency(),
                    intent.getStatus());
            log.info(" successfully initiated payment : {} ", response.status());
            return ResponseEntity.ok(response);
        }catch ( Exception ex ){
            log.error(" exception occurred : {}, with message : {} ", ex.getCause(),ex.getMessage());
            return ResponseEntity.status(500).build();
        }
    }
}
