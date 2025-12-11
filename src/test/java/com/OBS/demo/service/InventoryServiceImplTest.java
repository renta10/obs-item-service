package com.OBS.demo.service;

import com.OBS.demo.dto.InventoryCreateDTO;
import com.OBS.demo.entity.Inventory;
import com.OBS.demo.entity.Item;
import com.OBS.demo.repository.InventoryRepository;
import com.OBS.demo.repository.ItemRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
public class InventoryServiceImplTest {

    @Mock
    private InventoryRepository inventoryRepository;

    @Mock
    private ItemRepository itemRepository;

    @InjectMocks
    private InventoryServiceImpl inventoryService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }


    @Test
    void testAddInventoryTopUp() {
        Item item = new Item();
        item.setId(1L);
        item.setStock(10);

        InventoryCreateDTO dto = new InventoryCreateDTO();
        dto.setItemId(1L);
        dto.setQty(5);
        dto.setType(Inventory.InventoryType.T);

        when(itemRepository.findById(1L)).thenReturn(Optional.of(item));
        when(inventoryRepository.save(any(Inventory.class))).thenAnswer(i -> {
            Inventory inv = i.getArgument(0);
            inv.setCreatedAt(LocalDateTime.now());
            return inv;
        });

        InventoryCreateDTO result = inventoryService.addInventory(dto);

        assertEquals(15, item.getStock()); // stock bertambah
        verify(itemRepository, times(1)).save(item);
    }

    // Test Withdrawal
    @Test
    void testAddInventoryWithdrawal() {
        Item item = new Item();
        item.setId(1L);
        item.setStock(10);

        InventoryCreateDTO dto = new InventoryCreateDTO();
        dto.setItemId(1L);
        dto.setQty(3);
        dto.setType(Inventory.InventoryType.W);

        when(itemRepository.findById(1L)).thenReturn(Optional.of(item));
        when(inventoryRepository.save(any(Inventory.class))).thenAnswer(i -> {
            Inventory inv = i.getArgument(0);
            inv.setCreatedAt(LocalDateTime.now());
            return inv;
        });

        InventoryCreateDTO result = inventoryService.addInventory(dto);

        assertEquals(7, item.getStock());
        verify(itemRepository).save(item);
    }

    @Test
    void testWithdrawalNotEnoughStock() {
        Item item = new Item();
        item.setId(1L);
        item.setStock(2);

        InventoryCreateDTO dto = new InventoryCreateDTO();
        dto.setItemId(1L);
        dto.setQty(5);
        dto.setType(Inventory.InventoryType.W);

        when(itemRepository.findById(1L)).thenReturn(Optional.of(item));

        assertThrows(IllegalArgumentException.class, () -> {
            inventoryService.addInventory(dto);
        });
    }

    @Test
    void testItemNotFound() {
        InventoryCreateDTO dto = new InventoryCreateDTO();
        dto.setItemId(99L);

        when(itemRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> {
            inventoryService.addInventory(dto);
        });
    }
}
