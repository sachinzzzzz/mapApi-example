package com.map.backend.dtos;

import lombok.Data;

@Data
public class Requests {
    private double startLat;
    private double startLng;
    private double endLat;
    private double endLng;
    private String profile;
}
