package com.OBS.demo.service;

import com.OBS.demo.dto.InventoryCreateDTO;
import com.OBS.demo.entity.Inventory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface InventoryService {

    InventoryCreateDTO addInventory(InventoryCreateDTO dto);

     Page<InventoryCreateDTO> list(Pageable pageable);

     void delete(Long id);


}
