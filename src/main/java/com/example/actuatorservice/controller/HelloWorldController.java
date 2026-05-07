package com.example.actuatorservice.controller;

import com.example.actuatorservice.model.Greeting;
import com.example.actuatorservice.model.HelloRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.atomic.AtomicLong;

@RestController
public class HelloWorldController {

    private static final String template = "Hello, %s!";

    private final AtomicLong counter = new AtomicLong();



    @GetMapping("/hello-world")
    public Greeting sayHello(@RequestParam(name = "name", required = false, defaultValue = "Stranger") String name) {
        return new Greeting(counter.incrementAndGet(), String.format(template, name));
    }

    @GetMapping("/hello-world2")
    public ResponseEntity<String> sayHello2(@RequestParam(name = "name", required = false) String name){
        if (name == null || name.trim().isEmpty()){
            return ResponseEntity.badRequest().body("name parameter is null");
        }
        String message = String.format(template, name);
        return ResponseEntity.ok(message);
    }

    @PostMapping("/say-hello3")
    public ResponseEntity<String> sayHello3(@RequestBody HelloRequest request){
        String name = request.getName();
        String course = request.getCourse();
        if (name == null || name.trim().isEmpty()){
            return ResponseEntity.badRequest().body("NAme missing");
        }
        String message = String.format("Hello, %s!, youre in course %s", name, course);
        return ResponseEntity.ok(message);

    }
}
