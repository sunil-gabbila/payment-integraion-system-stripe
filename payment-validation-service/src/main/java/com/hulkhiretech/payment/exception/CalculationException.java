package com.hulkhiretech.payment.exception;

import org.springframework.http.HttpStatus;

import com.hulkhiretech.payment.constant.ErrorCodeEnum;

import lombok.Getter;

@Getter
public class CalculationException extends RuntimeException {

    private final String errorCode;
    private final String errorMessage;
    private final HttpStatus httpStatus;

    public CalculationException(String errorCode, String errorMessage, HttpStatus httpStatus) {
        super(errorMessage);
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
        this.httpStatus = httpStatus;
    }

    public CalculationException(ErrorCodeEnum errorDetails) {
        this(errorDetails.getErrorCode(), errorDetails.getErrorMessage(), errorDetails.getHttpStatus());
    }
}
