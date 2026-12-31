package com.hulkhiretech.payment.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import com.hulkhiretech.payment.service.interfaces.PaymentService;
import com.hulkhiretech.payment.util.JsonUtil;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;
    private final JsonUtil jsonUtil;

    @PostMapping("/v1/payments")
    public String createPayment(
            @RequestHeader("Hmac-Signature") String hmacSignature,
            @RequestBody String requestBody) {
        String canonicalRequestBody = jsonUtil.convertObjectToJson(requestBody);
        log.info("Incoming Hmac-Signature {}", hmacSignature);
        log.info("Incoming RequestBody: {}", canonicalRequestBody);
        return paymentService.createPayment(hmacSignature, canonicalRequestBody);
    }

}
