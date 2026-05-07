package com.example.actuatorservice.model;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"message", "height", "width", "area"})
public class BoxResponse   {

    private String message;
    private int height;
    private int width;
    private int area;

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

    public String getMessage() {
        return message;
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    public int getArea() {
        return area;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public void setArea(int area) {
        this.area = area;
    }
}
