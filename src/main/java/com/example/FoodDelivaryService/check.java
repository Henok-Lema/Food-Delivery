package com.example.FoodDelivaryService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class check {
    @GetMapping("/check")
    public String greet(){
        return "hello" ;
     }
}
