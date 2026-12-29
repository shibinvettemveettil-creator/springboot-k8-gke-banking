package com.svv.bank_order_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bank")
public class BankController {

    @GetMapping("/welcome")
    public String getName()
    {
        return "Welcome Shibin";
    }

    @GetMapping("/test")
    public String test()
    {
        return "Test1";
    }
}
