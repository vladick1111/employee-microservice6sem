package com.dolsoft.position_service.service;

import com.dolsoft.position_service.model.Position;
import com.dolsoft.position_service.repository.PositionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PositionService {
    
    @Autowired
    private PositionRepository positionRepository;
    
    public List<Position> getAllPositions() {
        return positionRepository.findAll();
    }
    
    public Position getPositionById(Long id) {
        return positionRepository.findById(id).orElse(null);
    }
    
    public Position createPosition(Position position) {
        return positionRepository.save(position);
    }
    
    public Position updatePosition(Long id, Position positionDetails) {
        Position position = positionRepository.findById(id).orElse(null);
        if (position != null) {
            position.setTitle(positionDetails.getTitle());
            position.setSalary(positionDetails.getSalary());
            return positionRepository.save(position);
        }
        return null;
    }
    
    public void deletePosition(Long id) {
        positionRepository.deleteById(id);
    }
}