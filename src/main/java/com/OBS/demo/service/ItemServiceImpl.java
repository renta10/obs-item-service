package com.OBS.demo.service;

import com.OBS.demo.dto.ItemCreateDTO;
import com.OBS.demo.entity.Item;
import com.OBS.demo.exception.NotFoundException;
import com.OBS.demo.repository.ItemRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemServiceImpl implements ItemService {

    @Autowired
    ItemRepository itemRepository;

    @Override
    public Page<Item> list(Pageable pageable) {
        return itemRepository.findAll(pageable);
    }

    @Transactional
    @Override
    public ItemCreateDTO save(ItemCreateDTO item) {

        Item entity;

        if (item.getId() == null) {
            entity = new Item();
        } else {
            entity = itemRepository.findById(item.getId())
                    .orElseThrow(() -> new NotFoundException("Data tidak ditemukan untuk ID: " + item.getId()));
        }
        entity.setName(item.getName());
        entity.setPrice(item.getPrice());
        entity.setStock(item.getStock());
        itemRepository.save(entity);
        return mapToDto(entity);
    }

    @Override
    public ItemCreateDTO findById(Long id) {
        Item entity = itemRepository.findById(id).orElseThrow(()->new RuntimeException("item tidak ditemukan"));
        return mapToDto(entity);
    }

    @Override
    public List<ItemCreateDTO> saveAll(List<ItemCreateDTO> items) {
        List<Item> entities = items.stream()
                .map(dto -> {
                    Item e = new Item();
                    e.setName(dto.getName());
                    e.setPrice(dto.getPrice());
                    e.setStock(dto.getStock());
                    return e;
                })
                .toList();

        List<Item> savedEntities = itemRepository.saveAll(entities);

        return savedEntities.stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public void delete(Long id) {
        itemRepository.findById(id).orElseThrow(()->new RuntimeException("item tidak ditemukan"));
        itemRepository.deleteById(id);
    }

    private ItemCreateDTO mapToDto(Item item) {
        ItemCreateDTO dto = new ItemCreateDTO();
        dto.setId(item.getId());
        dto.setName(item.getName());
        dto.setPrice(item.getPrice());
        dto.setStock(item.getStock());
        return dto;
    }
}
