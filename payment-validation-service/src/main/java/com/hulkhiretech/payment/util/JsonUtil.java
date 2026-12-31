package com.hulkhiretech.payment.util;

import java.util.LinkedHashMap;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hulkhiretech.payment.constant.ErrorCodeEnum;
import com.hulkhiretech.payment.exception.PaymentValidationException;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public final class JsonUtil {
    
    private final ObjectMapper objectMapper;
    private JsonUtil(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public String convertObjectToJson(Object object) {
        try {
            if (object instanceof String json) {
                Object parsedObject = objectMapper.readValue(json, Object.class);
                return objectMapper.writeValueAsString(parsedObject);
            }
            return objectMapper.writeValueAsString(object);
        } catch (JsonProcessingException e) {
            ErrorCodeEnum error = ErrorCodeEnum.JSON_FORMATTING_FAILED;
            throw new PaymentValidationException(
                    error.getErrorCode(),
                    error.getErrorMessage(),
                    HttpStatus.BAD_REQUEST
            );
        }
    }

    @SuppressWarnings("unchecked")
    public static String prepareFormattedJson(String body, ObjectMapper objectMapper) {
        if (body == null || body.isBlank()) {
            return "";
        }
        try {
            LinkedHashMap<String, Object> map =
                    objectMapper.readValue(body, LinkedHashMap.class);
            return objectMapper.writeValueAsString(map);
        } catch (JsonProcessingException e) {
            ErrorCodeEnum error = ErrorCodeEnum.JSON_FORMATTING_FAILED;
            throw new PaymentValidationException(
                    error.getErrorCode(),
                    error.getErrorMessage(),
                    HttpStatus.BAD_REQUEST
            );
        }
    }
}
