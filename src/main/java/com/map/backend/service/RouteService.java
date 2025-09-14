    package com.map.backend.service;

    import com.map.backend.dtos.Requests;
    import com.map.backend.dtos.Responses;
    import org.springframework.stereotype.Service;
    import org.springframework.web.client.RestTemplate;
    import org.springframework.http.*;

    import java.util.*;


    @Service
    public class RouteService {
        private static final String ORS_URL = "https://api.openrouteservice.org/v2/directions/";
        //private static final String ORS_URL = "https://api.openrouteservice.org/v2/directions/driving-car";


        private final String apiKey = "eyJvcmciOiI1YjNjZTM1OTc4NTExMTAwMDFjZjYyNDgiLCJpZCI6Ijg3YTUxODE1ZTZmNjQzMTFiMjI3MTRkZGUxYmZjNzY5IiwiaCI6Im11cm11cjY0In0=";
        public static List<Map<String, Object>> segments = new ArrayList<>();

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

            Map Res = restTemplate.postForObject(url, entity, Map.class);

            List<Map<String, Object>> routes = ((List<Map<String, Object>>) Res.get("routes"));
            Map<String, Object> route =  new HashMap<>();
            Map<String, Object> summary = new HashMap<>();
            route = routes.get(0);
            summary = (Map<String, Object>) route.get("summary");
            Double distance = (Double) summary.get("distance");
            Double duration = (Double) summary.get("duration");
            segments = (List<Map<String, Object>>)route.get("segments");
            //System.out.println(segments);
            String geometry = (String)route.get("geometry");

            return new Responses(distance, duration, geometry);
        }

    }