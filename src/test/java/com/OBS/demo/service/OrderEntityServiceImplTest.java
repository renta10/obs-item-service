package com.OBS.demo.service;

import com.OBS.demo.dto.OrderDto;
import com.OBS.demo.entity.Item;
import com.OBS.demo.entity.OrderEntity;
import com.OBS.demo.exception.InsufficientStockException;
import com.OBS.demo.repository.ItemRepository;
import com.OBS.demo.repository.OrderEntityRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
public class OrderEntityServiceImplTest {
    @Mock
    private OrderEntityRepository orderRepository;

    @Mock
    private ItemRepository itemRepository;

    @InjectMocks
    private OrderEntityServiceImpl orderService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }
    @Test
    void testCreateOrderSuccess() {
        Item item = new Item();
        item.setId(1L);
        item.setStock(10);
        item.setPrice(5000.0);

        OrderDto dto = new OrderDto();
        dto.setIdItem(1L);
        dto.setQty(3);

        when(itemRepository.findById(1L)).thenReturn(Optional.of(item));
        when(orderRepository.getLastOrderNo()).thenReturn("O5");
        when(orderRepository.save(any(OrderEntity.class))).thenAnswer(i -> {
            OrderEntity e = i.getArgument(0);
            e.setCreatedAt(LocalDateTime.now());
            return e;
        });

        var result = orderService.createOrder(dto);

        assertEquals(7, item.getStock()); // stock reduced
        verify(itemRepository).save(item);
        assertNotNull(result.getOrderNo());
    }

    @Test
    void testCreateOrderInsufficientStock() {
        Item item = new Item();
        item.setStock(2);

        OrderDto dto = new OrderDto();
        dto.setIdItem(1L);
        dto.setQty(5);

        when(itemRepository.findById(1L)).thenReturn(Optional.of(item));

        assertThrows(InsufficientStockException.class, () -> {
            orderService.createOrder(dto);
        });
    }

    @Test
    void testItemNotFound() {
        OrderDto dto = new OrderDto();
        dto.setIdItem(10L);

        when(itemRepository.findById(10L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> {
            orderService.createOrder(dto);
        });
    }
}
