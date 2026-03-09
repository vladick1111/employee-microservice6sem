package com.dolsoft.position_service.controller;

import com.dolsoft.position_service.model.Position;
import com.dolsoft.position_service.service.PositionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/positions")
public class PositionController {
    
    @Autowired
    private PositionService positionService;
    
    @GetMapping
    public ResponseEntity<List<Position>> getAllPositions() {
        return ResponseEntity.ok(positionService.getAllPositions());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Position> getPositionById(@PathVariable Long id) {
        Position position = positionService.getPositionById(id);
        return position != null ? 
            ResponseEntity.ok(position) : 
            ResponseEntity.notFound().build();
    }
    
    @PostMapping
    public ResponseEntity<Position> createPosition(@RequestBody Position position) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(positionService.createPosition(position));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Position> updatePosition(@PathVariable Long id, 
                                                   @RequestBody Position positionDetails) {
        Position updated = positionService.updatePosition(id, positionDetails);
        return updated != null ? 
            ResponseEntity.ok(updated) : 
            ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePosition(@PathVariable Long id) {
        positionService.deletePosition(id);
        return ResponseEntity.noContent().build();
    }
}