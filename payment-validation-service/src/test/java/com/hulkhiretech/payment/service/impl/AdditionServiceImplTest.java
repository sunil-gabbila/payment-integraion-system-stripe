package com.hulkhiretech.payment.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AdditionServiceImplTest {

    private AdditionServiceImpl additionService;

    @BeforeEach
    void setUp() {
        additionService = new AdditionServiceImpl();
    }

    @Test
    void calculateAndStoreSumStoresAndReturnsSum() {
        assertEquals(8, additionService.add(3, 5));
        assertEquals(8, additionService.getLatestSum());
    }

    @Test
    void getLatestSumReturnsZeroBeforeAnyCalculation() {
        assertEquals(0, additionService.getLatestSum());
    }
}