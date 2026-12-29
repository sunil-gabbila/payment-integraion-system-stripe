package com.hulkhiretech.payment.service.interfaces;

import com.hulkhiretech.payment.constant.ArithmeticOperation;

public interface AdditionService {

    int add(int val1, int val2);

    int subtract(int val1, int val2);

    int multiply(int val1, int val2);

    int divide(int val1, int val2);

    int raiseToPower(int base, int exponent);

    int calculate(String operation, int val1, int val2);

    int calculate(ArithmeticOperation operation, int val1, int val2);

    int getLatestValue();

    int getLatestResult();

    int getLatestSum();
}
