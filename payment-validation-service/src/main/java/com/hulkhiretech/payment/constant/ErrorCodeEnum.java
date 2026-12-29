package com.hulkhiretech.payment.constant;

import org.springframework.http.HttpStatus;

import lombok.Getter;

@Getter
public enum ErrorCodeEnum {

    CALCULATION_FAILED("CALC_001", "Calculation failed", HttpStatus.INTERNAL_SERVER_ERROR),
    OPERATION_REQUIRED("CALC_002", "Arithmetic operation is required", HttpStatus.BAD_REQUEST),
    UNSUPPORTED_OPERATION("CALC_003", "Unsupported arithmetic operation", HttpStatus.BAD_REQUEST),
    DIVISION_BY_ZERO("CALC_004", "Division by zero is not allowed", HttpStatus.BAD_REQUEST),
    POWER_OUT_OF_RANGE("CALC_005", "Power result is outside the supported integer range", HttpStatus.BAD_REQUEST);

    private final String errorCode;
    private final String errorMessage;
    private final HttpStatus httpStatus;

    ErrorCodeEnum(String errorCode, String errorMessage, HttpStatus httpStatus) {
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
        this.httpStatus = httpStatus;
    }
}
