package com.smartqueue.Smart_Queue.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class Main {

    @GetMapping("/greet")
    public String sayHello(){
        return "Hello Smart Queue;";
    }
}
