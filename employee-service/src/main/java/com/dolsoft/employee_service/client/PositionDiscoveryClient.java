package com.dolsoft.employee_service.client;

import com.dolsoft.employee_service.model.Position;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import java.util.List;

@Component
public class PositionDiscoveryClient {

    @Autowired
    private DiscoveryClient discoveryClient;

    public Position getPosition(Long id) {
        List<ServiceInstance> instances = discoveryClient.getInstances("POSITION-SERVICE");
        if (instances.isEmpty()) {
            return null;
        }
        String url = instances.get(0).getUri().toString() + "/api/positions/" + id;
        RestTemplate restTemplate = new RestTemplate();
        return restTemplate.getForObject(url, Position.class);
    }
}