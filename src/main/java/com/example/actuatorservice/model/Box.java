package com.example.actuatorservice.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Box {

    @JsonProperty("height")
    private int height;

    @JsonProperty("width")
    private int width;



    public Box() {
    }

    public Box(int height, int width) {
        this.height = height;
        this.width = width;

    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }


}
