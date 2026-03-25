package com.dolsoft.employee_service.model;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class Position {
    private Long id;
    private String title;
    private BigDecimal salary;
}