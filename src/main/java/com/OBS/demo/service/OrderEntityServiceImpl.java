package com.OBS.demo.service;

import com.OBS.demo.dto.ItemCreateDTO;
import com.OBS.demo.dto.OrderDto;
import com.OBS.demo.dto.OrderUpsertDto;
import com.OBS.demo.entity.Item;
import com.OBS.demo.entity.OrderEntity;
import com.OBS.demo.exception.InsufficientStockException;
import com.OBS.demo.repository.ItemRepository;
import com.OBS.demo.repository.OrderEntityRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class OrderEntityServiceImpl implements OrderEntityService{

    @Autowired
    private OrderEntityRepository orderRepository;


    @Autowired
    private ItemRepository itemRepository;

    @Transactional
    @Override
    public OrderUpsertDto createOrder(OrderDto orderDto) {
        Item item = itemRepository.findById(orderDto.getIdItem())
                .orElseThrow(() -> new IllegalArgumentException("Item not found"));

        if (item.getStock() < orderDto.getQty()) {
            throw new InsufficientStockException("Insufficient stock for item name: " + item.getName());
        }

        item.setStock(item.getStock() - orderDto.getQty());
        itemRepository.save(item);

        OrderEntity entity = new OrderEntity();
        entity.setItem(item);
        entity.setQty(orderDto.getQty());
        entity.setPriceAtOrder(item.getPrice());
        entity.setCreatedAt(LocalDateTime.now());
        entity.setOrderNo(generateOrderNo());

        OrderEntity saved = orderRepository.save(entity);
        return mapToDto(saved);
    }

    @Override
    public Page<OrderUpsertDto> list(Pageable pageable) {
        return orderRepository.findAll(pageable).map(this::mapToDto);
    }

    @Override
    public void delete(Long id) {
       OrderEntity orderEntity = orderRepository.findById(id).orElseThrow(()-> new RuntimeException(" order not found"));
       orderRepository.deleteById(id);
    }


    private String generateOrderNo() {
        String lastOrderNo = orderRepository.getLastOrderNo();

        if (lastOrderNo == null) {
            return "O1";
        }

        int lastNumber = Integer.parseInt(lastOrderNo.substring(1));
        int newNumber = lastNumber + 1;

        return "O" + newNumber;
    }

    private OrderUpsertDto mapToDto(OrderEntity saved){
        OrderUpsertDto result = new OrderUpsertDto();
        result.setId(saved.getId());
        result.setOrderNo(saved.getOrderNo());
        result.setQty(saved.getQty());
        result.setPriceAtOrder(saved.getPriceAtOrder());
        result.setCreatedAt(saved.getCreatedAt());
        if (saved.getItem() != null) {
            result.setIdItem(mapToItemCreateDto(saved.getItem()));
        } else {
            result.setIdItem(null);
        }        return result;
    }
    private ItemCreateDTO mapToItemCreateDto(Item item) {
        if (item == null) {
            return null;
        }

        ItemCreateDTO dto = new ItemCreateDTO();
        dto.setId(item.getId());
        dto.setName(item.getName());
        dto.setPrice(item.getPrice());
        dto.setStock(item.getStock());
        return dto;
    }
}
