package com.OBS.demo.controller;

import com.OBS.demo.dto.ItemCreateDTO;
import com.OBS.demo.entity.Item;
import com.OBS.demo.service.ItemService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
@Validated
public class ItemController {

    @Autowired
    private ItemService itemService;


    @GetMapping
    public Page<Item> list(Pageable pageable) {
        return itemService.list(pageable);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemCreateDTO> get(@PathVariable Long id) {
        ItemCreateDTO item = itemService.findById(id);
        return new ResponseEntity<>(item,HttpStatus.OK);
    }


    @PostMapping
    public ResponseEntity<ItemCreateDTO> create(@Valid @RequestBody ItemCreateDTO item) {
        ItemCreateDTO itemCreateDTO = itemService.save(item);
        return new ResponseEntity<>(itemCreateDTO,HttpStatus.OK);

    }

    @PostMapping("/list")
    public ResponseEntity<?> createList(@Valid @RequestBody List<ItemCreateDTO> createDTOS) {
        List<ItemCreateDTO> itemCreateDTO = itemService.saveAll(createDTOS);
        return new ResponseEntity<>(itemCreateDTO,HttpStatus.OK);

    }


    @DeleteMapping
    public ResponseEntity<?> delete(@PathVariable Long id) {
         itemService.delete(id);
        return ResponseEntity.ok("data success to delete");

    }


}
