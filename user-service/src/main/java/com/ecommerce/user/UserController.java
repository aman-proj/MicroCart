package com.ecommerce.user;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private Map<Integer,String> users = new HashMap<>();

    @PostMapping
    public String create(@RequestParam int id, @RequestParam String name){
        users.put(id,name);
        return "User created";
    }

    @GetMapping("/{id}")
    public String get(@PathVariable int id){
        return users.getOrDefault(id,"Not found");
    }
}
