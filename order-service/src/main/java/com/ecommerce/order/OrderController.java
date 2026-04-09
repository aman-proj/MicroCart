package com.ecommerce.order;

import org.springframework.web.bind.annotation.*;
import java.net.*;
import java.io.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    RateLimiter limiter = new RateLimiter();

    @PostMapping
    public String create(@RequestParam int userId, @RequestParam double amount){

        if(!limiter.allow(userId)){
            return "Rate limit exceeded";
        }

        try{
            URL u = new URL("http://localhost:8081/users/"+userId);
            HttpURLConnection c = (HttpURLConnection)u.openConnection();
            if(c.getResponseCode()!=200) return "User not found";

            URL p = new URL("http://localhost:8083/payment?amount="+amount);
            HttpURLConnection pc = (HttpURLConnection)p.openConnection();
            pc.setRequestMethod("POST");

            BufferedReader br = new BufferedReader(new InputStreamReader(pc.getInputStream()));
            String res = br.readLine();

            if(!res.equals("SUCCESS")) return "Payment failed";

        }catch(Exception e){
            return "Error";
        }

        return "Order placed";
    }
}
