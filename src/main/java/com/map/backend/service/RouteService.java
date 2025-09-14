package com.map.backend.service;

import com.map.backend.dtos.Requests;
import com.map.backend.dtos.Responses;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Service
public class RouteService {
    private static final String ORS_URL = "https://api.openrouteservice.org/v2/directions/";

    private final String apiKey = "YOUR_ORS_API_KEY";

    public Responses getRoute(Requests req) {
        String url = ORS_URL + req.getProfile();

        Map<String, Object> body = new HashMap<>();
        body.put("coordinates", Arrays.asList(
                Arrays.asList(req.getStartLng(), req.getStartLat()),  // note: ORS expects [lng, lat]
                Arrays.asList(req.getEndLng(), req.getEndLat())
        ));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", apiKey);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);
        RestTemplate restTemplate = new RestTemplate();

        Map Responses = restTemplate.postForObject(url, entity, Map.class);

        Map<String, Object> route = ((List<Map<String, Object>>) ((Map) Responses.get("routes")).get("features")).get(0);

        Map<String, Object> properties = (Map<String, Object>) route.get("properties");
        Map<String, Object> summary = (Map<String, Object>) properties.get("summary");

        double distance = ((Number) summary.get("distance")).doubleValue();
        double duration = ((Number) summary.get("duration")).doubleValue();

        Map<String, Object> geometry = (Map<String, Object>) route.get("geometry");
        String encoded = (String) geometry.get("coordinates").toString(); // usually encoded polyline

        return new Responses(distance, duration, encoded);
    }

}