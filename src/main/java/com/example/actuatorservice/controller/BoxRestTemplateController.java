package com.example.actuatorservice.controller;


import com.example.actuatorservice.model.Box;
import com.example.actuatorservice.model.BoxResponse;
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
@RequestMapping(path = "/microservice")
public class BoxRestTemplateController {

    private static final Logger logger = LogManager.getLogger(BoxRestTemplateController.class);

   @Autowired
    private RestTemplate restTemplate;

    @PostMapping("/create-box")
    public ResponseEntity<BoxResponse> createBox(@RequestBody Box box) {

        logger.info("here is my box sent from CLinet ");

        if (box.getHeight() <= 0 || box.getWidth() <= 0) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new BoxResponse("Height and width must be positive integers.", 0, 0, 0, false));
        }

        String calculationServiceUrl = "http://localhost:8082/calculate"; // adjust port as needed

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Box> requestEntity = new HttpEntity<>(box, headers);

        ResponseEntity<BoxResponse> response = restTemplate.exchange(
                calculationServiceUrl,
                HttpMethod.POST,
                requestEntity,
                BoxResponse.class
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response.getBody());
    }

}
