package com.hulkhiretech.payment.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PaymentController {

    @PostMapping("/v1/payments")
    public String createPayment(
            @RequestHeader("HMAC-Signature") String hmacSignature,
            @RequestBody String requestBody) {
        return "Payment created successfully";
    }
}
