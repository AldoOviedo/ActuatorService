package com.example.actuatorservice.model;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@JsonPropertyOrder({"message", "height", "width", "area", "perimeter", "isSquared"})
@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class BoxResponse   {

    private String message;
    private int height;
    private int width;
    private int area;
    private int perimeter;
    private boolean isSquared;
    public BoxResponse( String message, int height, int width) {
        this.area = height * width;
        this.width = width;
        this.height = height;
        this.message = message;
    }

    public BoxResponse(String message, int width, int height, int area, boolean b) {
        this.area = height * width;
        this.width = width;
        this.height = height;
        this.message = message;
    }

    public BoxResponse(String message, int width, int height, int area) {
        this.area = height * width;
        this.width = width;
        this.height = height;
        this.message = message;
    }


}
