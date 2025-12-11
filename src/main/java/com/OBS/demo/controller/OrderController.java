package com.OBS.demo.controller;

import com.OBS.demo.dto.OrderDto;
import com.OBS.demo.dto.OrderUpsertDto;
import com.OBS.demo.entity.OrderEntity;
import com.OBS.demo.service.OrderEntityService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@Validated
public class OrderController {

    @Autowired
    private OrderEntityService orderService;


    @GetMapping
    public Page<OrderUpsertDto> list(Pageable pageable) {
        return orderService.list(pageable);
    }


    @PostMapping
    public ResponseEntity<OrderUpsertDto> create(@Valid @RequestBody OrderDto dto) {
        OrderUpsertDto created = orderService.createOrder(dto);
        return ResponseEntity.ok(created);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        orderService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
