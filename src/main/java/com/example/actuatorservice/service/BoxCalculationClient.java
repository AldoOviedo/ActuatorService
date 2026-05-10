package com.example.actuatorservice.service;

import com.example.actuatorservice.model.Box;
import com.example.actuatorservice.model.BoxResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "CalculatorService", url = "http://localhost:8082")//REplace with actual eureka name
public interface BoxCalculationClient {

    @PostMapping("/calculate")
    ResponseEntity<BoxResponse> calculate(@RequestBody Box box);

}
