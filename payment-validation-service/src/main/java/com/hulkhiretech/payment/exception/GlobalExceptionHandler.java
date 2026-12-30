package com.hulkhiretech.payment.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CalculationException.class)
    public ResponseEntity<ErrorResponse> handleCalculationException(
            CalculationException exception) {
        ErrorResponse response = new ErrorResponse(
                exception.getErrorCode(),
                exception.getErrorMessage());
        return ResponseEntity.status(exception.getHttpStatus()).body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(Exception exception) {
        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
        ErrorResponse response = new ErrorResponse(
            "INTERNAL_SERVER_ERROR",
            exception.getMessage()
        );
        return ResponseEntity.status(status).body(response);
    }

    @ExceptionHandler(PaymentValidationException.class)
    public ResponseEntity<ErrorResponse> handlePaymentValidationException(
            PaymentValidationException exception) {
        ErrorResponse response = new ErrorResponse(
                exception.getErrorCode(),
                exception.getErrorMessage());
        return ResponseEntity.status(exception.getHttpStatus()).body(response);
    }

}
