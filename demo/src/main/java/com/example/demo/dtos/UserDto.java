package com.example.demo.dtos;

import java.math.BigDecimal;
import java.util.UUID;

public record UserDto (UUID resourceId, String name, BigDecimal age) {
    
}
