package com.OBS.demo.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class OrderDto {

    private Long id;
    private Long idItem;
    private Integer qty;
    private LocalDateTime createdAt = LocalDateTime.now();
}
