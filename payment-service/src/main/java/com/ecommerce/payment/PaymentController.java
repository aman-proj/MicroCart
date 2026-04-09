package com.ecommerce.payment;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    @PostMapping
    public String pay(@RequestParam double amount){
        if(amount<10000) return "SUCCESS";
        return "FAILED";
    }
}
