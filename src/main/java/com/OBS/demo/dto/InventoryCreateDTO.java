package com.OBS.demo.dto;

import com.OBS.demo.entity.Inventory;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class InventoryCreateDTO {
    @NotNull(message = "item id cannot be null")
    private Long itemId;
    @NotNull(message = "quantyty cannot be null")
    private Integer qty;
    @NotNull
    private Inventory.InventoryType type;; // T or W
    private LocalDateTime createdAt = LocalDateTime.now();
}
