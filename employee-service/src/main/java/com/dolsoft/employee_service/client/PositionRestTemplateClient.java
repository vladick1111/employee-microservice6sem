package com.dolsoft.employee_service.client;

import com.dolsoft.employee_service.model.Position;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class PositionRestTemplateClient {

    @Autowired
    private RestTemplate restTemplate;

    public Position getPosition(Long id) {
        String url = "http://POSITION-SERVICE/api/positions/" + id;
        return restTemplate.getForObject(url, Position.class);
    }
}