package com.hulkhiretech.payment.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hulkhiretech.payment.service.interfaces.AdditionService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
@RequiredArgsConstructor
public class AdditionController {

    private final AdditionService additionService;

    @PostMapping("/calculate")
    public int calculate(
            @RequestParam String operation,
            @RequestParam int val1,
            @RequestParam int val2) {
        log.info("POST calculate request received: operation={}, val1={}, val2={}",
                operation, val1, val2);
        int result = additionService.calculate(operation, val1, val2);
        log.info("POST calculate result: {}", result);
        return result;
    }
}
 