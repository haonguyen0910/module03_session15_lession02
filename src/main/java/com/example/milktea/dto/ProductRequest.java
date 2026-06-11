package com.example.milktea.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductRequest {

    @NotBlank
    private String name;

    @NotBlank
    private String description;

    @DecimalMin("0.0")
    private BigDecimal price;

    @NotBlank
    private String size;

    private String toppings;
}
