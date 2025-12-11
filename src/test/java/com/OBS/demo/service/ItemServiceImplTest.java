package com.OBS.demo.service;

import com.OBS.demo.dto.ItemCreateDTO;
import com.OBS.demo.entity.Item;
import com.OBS.demo.exception.NotFoundException;
import com.OBS.demo.repository.ItemRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
public class ItemServiceImplTest {
    @Mock
    private ItemRepository itemRepository;

    @InjectMocks
    private ItemServiceImpl itemService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }



    @Test
    void testFindById_ItemNotFound() {
        Long id = 99L;

        when(itemRepository.findById(id)).thenReturn(Optional.empty());

        RuntimeException ex =
                assertThrows(RuntimeException.class, () -> itemService.findById(id));

        assertEquals("item tidak ditemukan", ex.getMessage());
    }


    @Test
    void testDelete_ItemNotFound() {
        Long id = 55L;

        when(itemRepository.findById(id)).thenReturn(Optional.empty());

        RuntimeException ex =
                assertThrows(RuntimeException.class, () -> itemService.delete(id));

        assertEquals("item tidak ditemukan", ex.getMessage());

        verify(itemRepository, never()).deleteById(any());
    }


    @Test
    void testSave_UpdateItemNotFound() {
        ItemCreateDTO dto = new ItemCreateDTO();
        dto.setId(10L);
        dto.setName("Test Item");
        dto.setPrice(1000.0);
        dto.setStock(5);

        when(itemRepository.findById(dto.getId()))
                .thenReturn(Optional.empty());

        NotFoundException ex =
                assertThrows(NotFoundException.class, () -> itemService.save(dto));

        assertEquals("Data tidak ditemukan untuk ID: 10", ex.getMessage());
    }
}
