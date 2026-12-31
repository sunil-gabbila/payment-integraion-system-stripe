package com.hulkhiretech.payment.constant;

public enum ErrorCodeEnum {

    CALCULATION_FAILED("1001", "Calculation failed"),
    OPERATION_REQUIRED("1002", "Arithmetic operation is required"),
    UNSUPPORTED_OPERATION("1003", "Unsupported arithmetic operation"),
    DIVISION_BY_ZERO("1004", "Division by zero is not allowed"),
    POWER_OUT_OF_RANGE("1005", "Power result is outside the supported integer range"),
    INVALID_HMAC_SIGNATURE("1006", "Invalid HMAC signature"),
    HMAC_GENERATION_FAILED("1007", "Unable to generate HMAC signature"),
    JSON_FORMATTING_FAILED("1008", "JSON formatting failed");

    private final String errorCode;
    private final String errorMessage;

    ErrorCodeEnum(String errorCode, String errorMessage) {
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }
}
