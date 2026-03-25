package com.dolsoft.employee_service.client;

import com.dolsoft.employee_service.model.Position;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "POSITION-SERVICE")
public interface PositionFeignClient {

    @GetMapping("/api/positions/{id}")
    Position getPosition(@PathVariable("id") Long id);
}