package com.OBS.demo.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NonNull;

@Data
public class ItemCreateDTO {
    private Long id;

    @NotNull(message = "name cannot be null")
    private String name;
    @NotNull(message = "price cannot be null")
    private Double price;
    @NotNull(message = "stock cannot be null")
    private Integer stock ;
}
