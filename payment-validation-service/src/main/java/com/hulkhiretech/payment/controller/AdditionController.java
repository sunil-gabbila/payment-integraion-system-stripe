package com.hulkhiretech.payment.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.atomic.AtomicInteger;

@Slf4j
@RestController
@RequestMapping("/add")
public class AdditionController {

    private final AtomicInteger latestSum = new AtomicInteger();

    @PostMapping
    public int add(@RequestParam int val1, @RequestParam int val2) {
        log.info("POST add request received: val1={}, val2={}", val1, val2);
        int sumResult = val1 + val2;
        latestSum.set(sumResult);
        log.info("POST add result: {}", sumResult);

        return sumResult;
    }

    @GetMapping
    public int retrieve() {
        int updatedData = latestSum.get();
        log.info("GET retrieve result: {}", updatedData);

        return updatedData;
    }
}
 