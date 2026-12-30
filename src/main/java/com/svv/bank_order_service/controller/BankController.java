package com.svv.bank_order_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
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

    @GetMapping("/exception/{id}")
    public void exception(@PathVariable int id)
    {
        if(id == 1)
        {
            throw new IllegalStateException("svv illegal state exception");
        }
        if(id == 2)
        {
            throw new ArithmeticException("svv arithmetic exception");
        }
        if(id == 3)
        {
            throw new IndexOutOfBoundsException("svv index bound exception");
        }
    }


}
