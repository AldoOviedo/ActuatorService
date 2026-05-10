package com.example.actuatorservice.controller;

import com.example.actuatorservice.model.Box;
import com.example.actuatorservice.model.BoxResponse;
import com.example.actuatorservice.service.BoxCalculationClient;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping(path = "/feign")
public class BoxFeignController {

    //fields

    private static final Logger logger = LogManager.getLogger(BoxFeignController.class);

    @Autowired
    private RestTemplate restTemplate;

    private final BoxCalculationClient boxCalculationClient;

    public BoxFeignController(BoxCalculationClient boxCalculationClient) {
        this.boxCalculationClient = boxCalculationClient;
    }

    @PostMapping
    public ResponseEntity<BoxResponse> createBox(@RequestBody Box box) {

        logger.info("here is my box sent from CLinet ");

        if (box.getHeight() <= 0 || box.getWidth() <= 0) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BoxResponse("Height and width must be positive integers.", 0, 0, 0, false));
        }




        ResponseEntity<BoxResponse> response = boxCalculationClient.calculate(box);

        return ResponseEntity.status(HttpStatus.CREATED).body(response.getBody());
    }
}
