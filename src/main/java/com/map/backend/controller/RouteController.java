package com.map.backend.controller;

import com.map.backend.dtos.Requests;
import com.map.backend.dtos.Responses;
import com.map.backend.service.RouteService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class RouteController {

    private final RouteService routeService;

    public RouteController(RouteService routeService) {
        this.routeService = routeService;
    }

    @PostMapping("/routes")
    public Responses getRoute(@RequestBody Requests request) {
        return routeService.getRoute(request);
    }
}
