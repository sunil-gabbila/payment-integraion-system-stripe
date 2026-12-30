package com.hulkhiretech.payment.service.interfaces;

public interface HmacService {
    String generateHmacSignature(String requestBody);
    void validateHmacSignature(String hmacSignature, String requestBody);
}
