package com.OBS.demo.service;

import com.OBS.demo.dto.ItemCreateDTO;
import com.OBS.demo.entity.Item;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ItemService {
    Page<Item> list(Pageable pageable);

    ItemCreateDTO save(ItemCreateDTO item);

    ItemCreateDTO findById(Long id);

    List<ItemCreateDTO> saveAll(List<ItemCreateDTO> items);

    void delete(Long id);
}
