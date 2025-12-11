package com.OBS.demo.service;

import com.OBS.demo.dto.InventoryCreateDTO;
import com.OBS.demo.entity.Inventory;
import com.OBS.demo.entity.Item;
import com.OBS.demo.repository.InventoryRepository;
import com.OBS.demo.repository.ItemRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class InventoryServiceImpl implements InventoryService{

    @Autowired
    private InventoryRepository inventoryRepository;


    @Autowired
    private ItemRepository itemRepository;

    @Transactional
    @Override
    public InventoryCreateDTO addInventory(InventoryCreateDTO dto) {
        Item item = itemRepository.findById(dto.getItemId())
                .orElseThrow(() -> new IllegalArgumentException("Item not found"));

        if (dto.getType() == Inventory.InventoryType.T) {
            item.setStock(item.getStock() + dto.getQty());
        }
        else if (dto.getType() == Inventory.InventoryType.W) {
            if (item.getStock() < dto.getQty()) {
                throw new IllegalArgumentException("Not enough stock");
            }
            item.setStock(item.getStock() - dto.getQty());
        }

        itemRepository.save(item);

        Inventory inv = new Inventory();
        inv.setItem(item);
        inv.setQty(dto.getQty());
        inv.setType(dto.getType());
        inv.setCreatedAt(LocalDateTime.now());

        Inventory saved = inventoryRepository.save(inv);
        return mapToDTO(saved);
    }

    @Override
    public Page<InventoryCreateDTO> list(Pageable pageable) {
        return inventoryRepository.findAll(pageable).map(this::mapToDTO);
    }

    @Override
    public void delete(Long id) {
        itemRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Item not found"));
        itemRepository.deleteById(id);
    }

    private InventoryCreateDTO mapToDTO(Inventory saved){
        InventoryCreateDTO result = new InventoryCreateDTO();
        result.setItemId(saved.getItem().getId());
        result.setQty(saved.getQty());
        result.setType(saved.getType());
        result.setCreatedAt(saved.getCreatedAt());
        return result;
    }
}
