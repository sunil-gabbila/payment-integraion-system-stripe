package com.hulkhiretech.payment.service.impl;

import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.hulkhiretech.payment.constant.ArithmeticOperation;
import com.hulkhiretech.payment.constant.ErrorCodeEnum;
import com.hulkhiretech.payment.exception.CalculationException;
import com.hulkhiretech.payment.service.interfaces.AdditionService;

@Service
public class AdditionServiceImpl implements AdditionService {

    private static final Logger log = LoggerFactory.getLogger(AdditionServiceImpl.class);
    private final AtomicInteger latestResult = new AtomicInteger();

    @Override
    public int add(int val1, int val2) {
        try {
            int result = val1 + val2;
            latestResult.set(result);
            log.info("Calculated and stored addition result: {}", result);
            return result;
        } catch (CalculationException exception) {
            throw exception;
        } catch (Exception exception) {
            log.error("Unexpected error while adding values", exception);
            ErrorCodeEnum errorDetails = ErrorCodeEnum.CALCULATION_FAILED;
            throw new CalculationException(
                errorDetails.getErrorCode(),
                errorDetails.getErrorMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    public int subtract(int val1, int val2) {
        try {
            int result = val1 - val2;
            latestResult.set(result);
            log.info("Calculated and stored subtraction result: {}", result);
            return result;
        } catch (CalculationException exception) {
            throw exception;
        } catch (Exception exception) {
            log.error("Unexpected error while subtracting values", exception);
            ErrorCodeEnum errorDetails = ErrorCodeEnum.CALCULATION_FAILED;
            throw new CalculationException(
                errorDetails.getErrorCode(),
                errorDetails.getErrorMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    public int multiply(int val1, int val2) {
        try {
            int result = val1 * val2;
            latestResult.set(result);
            log.info("Calculated and stored multiplication result: {}", result);
            return result;
        } catch (CalculationException exception) {
            throw exception;
        } catch (Exception exception) {
            log.error("Unexpected error while multiplying values", exception);
            ErrorCodeEnum errorDetails = ErrorCodeEnum.CALCULATION_FAILED;
            throw new CalculationException(
                errorDetails.getErrorCode(),
                errorDetails.getErrorMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    public int divide(int val1, int val2) {
        try {
            if (val2 == 0) {
                ErrorCodeEnum errorDetails = ErrorCodeEnum.DIVISION_BY_ZERO;
                throw new CalculationException(
                    errorDetails.getErrorCode(),
                    errorDetails.getErrorMessage(),
                    HttpStatus.BAD_REQUEST
                );
            }

            int result = val1 / val2;
            latestResult.set(result);
            log.info("Calculated and stored division result: {}", result);
            return result;
        } catch (CalculationException exception) {
            throw exception;
        } catch (Exception exception) {
            log.error("Unexpected error while dividing values", exception);
            ErrorCodeEnum errorDetails = ErrorCodeEnum.CALCULATION_FAILED;
            throw new CalculationException(
                errorDetails.getErrorCode(),
                errorDetails.getErrorMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    public int raiseToPower(int base, int exponent) {
        try {
            double poweredValue = Math.pow(base, exponent);
            if (!Double.isFinite(poweredValue)
                    || poweredValue > Integer.MAX_VALUE
                    || poweredValue < Integer.MIN_VALUE) {
                ErrorCodeEnum errorDetails = ErrorCodeEnum.POWER_OUT_OF_RANGE;
                throw new CalculationException(
                    errorDetails.getErrorCode(),
                    errorDetails.getErrorMessage(),
                    HttpStatus.BAD_REQUEST
                );
            }

            int result = (int) poweredValue;
            latestResult.set(result);
            log.info("Calculated and stored power result: {}", result);
            return result;
        } catch (CalculationException exception) {
            throw exception;
        } catch (Exception exception) {
            log.error("Unexpected error while calculating power", exception);
            ErrorCodeEnum errorDetails = ErrorCodeEnum.CALCULATION_FAILED;
            throw new CalculationException(
                errorDetails.getErrorCode(),
                errorDetails.getErrorMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    public int calculate(String operation, int val1, int val2) {
        try {
            if (operation == null || operation.isBlank()) {
                ErrorCodeEnum errorDetails = ErrorCodeEnum.OPERATION_REQUIRED;
                throw new CalculationException(
                    errorDetails.getErrorCode(),
                    errorDetails.getErrorMessage(),
                    HttpStatus.BAD_REQUEST
                );
            }

            String normalizedOperation = operation.trim()
                    .toUpperCase()
                    .replace("-", "")
                    .replace("_", "")
                    .replace(" ", "");

            switch (normalizedOperation) {
                case "ADD":
                case "ADDITION":
                case "SUM":
                    return add(val1, val2);
                case "SUBTRACT":
                case "SUBTRACTION":
                case "MINUS":
                case "SUB":
                    return subtract(val1, val2);
                case "MULTIPLY":
                case "MULTIPLICATION":
                case "PRODUCT":
                case "MUL":
                    return multiply(val1, val2);
                case "DIVIDE":
                case "DIVISION":
                case "QUOTIENT":
                case "DIV":
                    return divide(val1, val2);
                case "POWER":
                case "POW":
                case "EXPONENT":
                    return raiseToPower(val1, val2);
                default:
                    ErrorCodeEnum errorDetails = ErrorCodeEnum.UNSUPPORTED_OPERATION;
                    throw new CalculationException(
                        errorDetails.getErrorCode(),
                        errorDetails.getErrorMessage(),
                        HttpStatus.BAD_REQUEST
                    );
            }
        } catch (CalculationException exception) {
            throw exception;
        } catch (Exception exception) {
            log.error("Unexpected error while calculating with string operation", exception);
            ErrorCodeEnum errorDetails = ErrorCodeEnum.CALCULATION_FAILED;
            throw new CalculationException(
                errorDetails.getErrorCode(),
                errorDetails.getErrorMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    public int calculate(ArithmeticOperation operation, int val1, int val2) {
        try {
            if (operation == null) {
                ErrorCodeEnum errorDetails = ErrorCodeEnum.OPERATION_REQUIRED;
                throw new CalculationException(
                    errorDetails.getErrorCode(),
                    errorDetails.getErrorMessage(),
                    HttpStatus.BAD_REQUEST
                );
            }

            switch (operation) {
                case ADD:
                    return add(val1, val2);
                case SUBTRACT:
                    return subtract(val1, val2);
                case MULTIPLY:
                    return multiply(val1, val2);
                case DIVIDE:
                    return divide(val1, val2);
                case POWER:
                    return raiseToPower(val1, val2);
                default:
                    ErrorCodeEnum errorDetails = ErrorCodeEnum.UNSUPPORTED_OPERATION;
                    throw new CalculationException(
                        errorDetails.getErrorCode(),
                        errorDetails.getErrorMessage(),
                        HttpStatus.BAD_REQUEST
                    );
            }
        } catch (CalculationException exception) {
            throw exception;
        } catch (Exception exception) {
            log.error("Unexpected error while calculating with enum operation", exception);
            ErrorCodeEnum errorDetails = ErrorCodeEnum.CALCULATION_FAILED;
            throw new CalculationException(
                errorDetails.getErrorCode(),
                errorDetails.getErrorMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    public int getLatestValue() {
        try {
            return getLatestResult();
        } catch (CalculationException exception) {
            throw exception;
        } catch (Exception exception) {
            log.error("Unexpected error while retrieving latest value", exception);
            ErrorCodeEnum errorDetails = ErrorCodeEnum.CALCULATION_FAILED;
            throw new CalculationException(
                errorDetails.getErrorCode(),
                errorDetails.getErrorMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    public int getLatestResult() {
        try {
            int result = latestResult.get();
            log.info("Retrieved latest arithmetic result: {}", result);
            return result;
        } catch (CalculationException exception) {
            throw exception;
        } catch (Exception exception) {
            log.error("Unexpected error while retrieving latest result", exception);
            ErrorCodeEnum errorDetails = ErrorCodeEnum.CALCULATION_FAILED;
            throw new CalculationException(
                errorDetails.getErrorCode(),
                errorDetails.getErrorMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @Override
    public int getLatestSum() {
        try {
            return getLatestResult();
        } catch (CalculationException exception) {
            throw exception;
        } catch (Exception exception) {
            log.error("Unexpected error while retrieving latest sum", exception);
            ErrorCodeEnum errorDetails = ErrorCodeEnum.CALCULATION_FAILED;
            throw new CalculationException(
                errorDetails.getErrorCode(),
                errorDetails.getErrorMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }
}
