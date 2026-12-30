package com.hulkhiretech.payment.service.impl;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.hulkhiretech.payment.constant.ErrorCodeEnum;
import com.hulkhiretech.payment.exception.PaymentValidationException;
import com.hulkhiretech.payment.service.interfaces.HmacService;
import com.hulkhiretech.payment.service.interfaces.PaymentService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {
    private final HmacService hmacService;

    @Override
    public String createPayment(String hmacSignature, String requestBody) {
        if (hmacSignature == null || hmacSignature.isEmpty()) {
            log.error("HMAC signature is missing or empty");
            ErrorCodeEnum error = ErrorCodeEnum.INVALID_HMAC_SIGNATURE;
            throw new PaymentValidationException(
                    error.getErrorCode(),
                    error.getErrorMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
        log.info("Processing payment with HMAC signature: {}", hmacSignature);
        log.info("Request body: {}", requestBody);
        hmacService.validateHmacSignature(hmacSignature, requestBody);
        return "Payment created successfully";
    }
}
