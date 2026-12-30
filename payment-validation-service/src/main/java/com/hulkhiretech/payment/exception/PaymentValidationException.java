package com.hulkhiretech.payment.exception;

import org.springframework.http.HttpStatus;

import com.hulkhiretech.payment.constant.ErrorCodeEnum;

import lombok.Data;

@Data
public class PaymentValidationException extends RuntimeException {
    private final String errorCode;
    private final String errorMessage;
    private final HttpStatus httpStatus;

    public PaymentValidationException(String errorCode, String errorMessage, HttpStatus httpStatus) {
        super(errorMessage);
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
        this.httpStatus = httpStatus;
    }

    public PaymentValidationException(ErrorCodeEnum errorDetails) {
        this(errorDetails.getErrorCode(), errorDetails.getErrorMessage(), HttpStatus.BAD_REQUEST);
    }

    public PaymentValidationException(ErrorCodeEnum errorDetails, HttpStatus httpStatus) {
        this(errorDetails.getErrorCode(), errorDetails.getErrorMessage(), httpStatus);
    }
}
