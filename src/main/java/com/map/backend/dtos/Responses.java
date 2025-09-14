package com.map.backend.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Responses {
    private double distance;  // meters
    private double duration;  // seconds
    private String geometry;  // encoded polyline from ORS
    public static Object segments;

}
