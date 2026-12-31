package com.hulkhiretech.payment.service.impl;

import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.hulkhiretech.payment.constant.ErrorCodeEnum;
import com.hulkhiretech.payment.exception.PaymentValidationException;
import com.hulkhiretech.payment.service.interfaces.HmacService;
import com.hulkhiretech.payment.util.JsonUtil;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class HmcServiceImpl implements HmacService {

    private final JsonUtil jsonUtil;

    @Value("${mysecretKey}")
    private String secretKey;

    @Override
    public String generateHmacSignature(String requestBody) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            SecretKeySpec keySpec = new SecretKeySpec(
                    secretKey.getBytes(StandardCharsets.UTF_8),
                    "HmacSHA256");
            mac.init(keySpec);
            byte[] signature = mac.doFinal(
                    requestBody.getBytes(StandardCharsets.UTF_8));
            // Convert HMAC to Base64
            String hmacSignature = Base64.getEncoder().encodeToString(signature);
            log.info("Generated Hmac-Sign: {}", hmacSignature);
            return hmacSignature;

        } catch (NoSuchAlgorithmException | InvalidKeyException exception) {
            ErrorCodeEnum error = ErrorCodeEnum.HMAC_GENERATION_FAILED;
            throw new PaymentValidationException(
                    error.getErrorCode(),
                    error.getErrorMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public void validateHmacSignature(String hmacSignature, String requestBody) {
        log.info("Service Layer Recived the RequestBody : {}", requestBody);
        String canonicalJsonString = jsonUtil.convertObjectToJson(requestBody);
        log.info("Converted JsonString :{}", canonicalJsonString);
        String expectedSignature = generateHmacSignature(canonicalJsonString);
        boolean signaturesMatch = hmacSignature != null
                && MessageDigest.isEqual(
                        expectedSignature.getBytes(StandardCharsets.UTF_8),
                        hmacSignature.getBytes(StandardCharsets.UTF_8));

        if (!signaturesMatch) {
            ErrorCodeEnum error = ErrorCodeEnum.INVALID_HMAC_SIGNATURE;
            throw new PaymentValidationException(
                    error.getErrorCode(),
                    error.getErrorMessage(),
                    HttpStatus.CONFLICT);
        }
    }
}
