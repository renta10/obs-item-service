package com.OBS.demo.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class OrderUpsertDto {
    private Long id;
    private String orderNo;
    private Integer qty;
    private Double priceAtOrder;
    private LocalDateTime createdAt ;
    private ItemCreateDTO idItem;

}
