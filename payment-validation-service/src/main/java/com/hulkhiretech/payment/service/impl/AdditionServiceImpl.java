package com.hulkhiretech.payment.service.impl;

import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.hulkhiretech.payment.constant.ArithmeticOperation;
import com.hulkhiretech.payment.service.interfaces.AdditionService;

@Service
public class AdditionServiceImpl implements AdditionService {

    private static final Logger log = LoggerFactory.getLogger(AdditionServiceImpl.class);
    private final AtomicInteger latestResult = new AtomicInteger();

    @Override
    public int add(int val1, int val2) {
        int result = val1 + val2;
        latestResult.set(result);
        log.info("Calculated and stored addition result: {}", result);
        return result;
    }

    @Override
    public int subtract(int val1, int val2) {
        int result = val1 - val2;
        latestResult.set(result);
        log.info("Calculated and stored subtraction result: {}", result);
        return result;
    }

    @Override
    public int multiply(int val1, int val2) {
        int result = val1 * val2;
        latestResult.set(result);
        log.info("Calculated and stored multiplication result: {}", result);
        return result;
    }

    @Override
    public int divide(int val1, int val2) {
        if (val2 == 0) {
            throw new IllegalArgumentException("Division by zero is not allowed");
        }

        int result = val1 / val2;
        latestResult.set(result);
        log.info("Calculated and stored division result: {}", result);
        return result;
    }

    @Override
    public int raiseToPower(int base, int exponent) {
        double poweredValue = Math.pow(base, exponent);
        if (!Double.isFinite(poweredValue)
                || poweredValue > Integer.MAX_VALUE
                || poweredValue < Integer.MIN_VALUE) {
            throw new ArithmeticException("Power result is outside the supported integer range");
        }

        int result = (int) poweredValue;
        latestResult.set(result);
        log.info("Calculated and stored power result: {}", result);
        return result;
    }

    @Override
    public int calculate(String operation, int val1, int val2) {
        if (operation == null || operation.isBlank()) {
            throw new IllegalArgumentException("Operation is required");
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
                throw new IllegalArgumentException("Unsupported operation: " + operation);
        }
    }

    @Override
    public int calculate(ArithmeticOperation operation, int val1, int val2) {
        if (operation == null) {
            throw new IllegalArgumentException("Operation is required");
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
                throw new IllegalArgumentException("Unsupported operation: " + operation);
        }
    }

    @Override
    public int getLatestResult() {
        int result = latestResult.get();
        log.info("Retrieved latest arithmetic result: {}", result);
        return result;
    }

    @Override
    public int getLatestSum() {
        return getLatestResult();
    }
}
