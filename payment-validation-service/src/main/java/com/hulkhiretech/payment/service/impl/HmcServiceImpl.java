package com.hulkhiretech.payment.service.impl;

import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.hulkhiretech.payment.constant.ErrorCodeEnum;
import com.hulkhiretech.payment.exception.PaymentValidationException;
import com.hulkhiretech.payment.service.interfaces.HmacService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class HmcServiceImpl implements HmacService {

    @Value("${mysecretKey}")
    private String secretKey;

    @Override
    public String generateHmacSignature(String requestBody) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            SecretKeySpec keySpec = new SecretKeySpec(
                    secretKey.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
            mac.init(keySpec);
            byte[] signature = mac.doFinal(requestBody.getBytes(StandardCharsets.UTF_8));
            String hmacSignature = HexFormat.of().formatHex(signature);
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
        String expectedSignature = generateHmacSignature(requestBody);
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
