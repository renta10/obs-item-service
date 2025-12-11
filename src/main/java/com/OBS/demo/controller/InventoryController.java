package com.OBS.demo.controller;

import com.OBS.demo.dto.InventoryCreateDTO;
import com.OBS.demo.entity.Inventory;
import com.OBS.demo.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventories")
@Validated
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @GetMapping
    public Page<InventoryCreateDTO> list(Pageable pageable) {
        return inventoryService.list(pageable);
    }


    @PostMapping
    public ResponseEntity<InventoryCreateDTO> add(@Valid @RequestBody InventoryCreateDTO inventoryCreateDTO) {
        InventoryCreateDTO saved = inventoryService.addInventory(inventoryCreateDTO);
        return new ResponseEntity<>(saved, HttpStatus.OK);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        inventoryService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
