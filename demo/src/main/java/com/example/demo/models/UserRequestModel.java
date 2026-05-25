package com.example.demo.models;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record UserRequestModel (
    @NotBlank(message = "El nombre es requerido") String name,
    @NotNull (message = "El precio es requerido") @Positive(message= "El precio debe ser mayor a 0") BigDecimal age){

}
