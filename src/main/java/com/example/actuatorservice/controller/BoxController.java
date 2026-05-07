package com.example.actuatorservice.controller;

import com.example.actuatorservice.model.Box;
import com.example.actuatorservice.model.BoxResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BoxController {

    @PostMapping("/create-box")
    public ResponseEntity<BoxResponse> createBox(@RequestBody Box box) {
        if (box.getHeight() <= 0 || box.getWidth() <= 0){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new BoxResponse("heigh and width must be positive", 0,0,0));
        }

       BoxResponse response = new BoxResponse(
                String.format("Box created with heigh %d, and width %d", box.getHeight(), box.getWidth()),
               box.getWidth(),
               box.getHeight() 
       );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }
}
