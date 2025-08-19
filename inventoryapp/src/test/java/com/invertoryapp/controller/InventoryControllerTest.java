package com.invertoryapp.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.invertoryapp.dto.InventoryDto;
import com.invertoryapp.exception.*;
import com.invertoryapp.service.InventoryService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class InventoryControllerTest {

    @Mock
    private InventoryService inventoryService;

    @InjectMocks
    private InventoryController inventoryController;

    @Autowired
    private MockMvc mockMvc;

    private ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(inventoryController).build();
    }

    @Test
    void addInventory_ShouldReturnCreated_WhenValidRequest() throws Exception {
        InventoryDto inventoryDto = new InventoryDto(1, "P001", 10);
        when(inventoryService.addInventory(any(InventoryDto.class))).thenReturn(inventoryDto);

        mockMvc.perform(post("/inventoryApi/inventory")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(inventoryDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.productCode").value("P001"));
    }

    @Test
    void getInventory_ShouldReturnInventory_WhenFound() throws Exception {
        InventoryDto inventoryDto = new InventoryDto(1, "P001", 10);
        when(inventoryService.getInventory(1)).thenReturn(inventoryDto);

        mockMvc.perform(get("/inventoryApi/inventory/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.productCode").value("P001"));
    }

    @Test
    void getInventory_ShouldReturnNotFound_WhenNotFound() throws Exception {
        when(inventoryService.getInventory(1)).thenThrow(new InventoryNotFoundException("Inventory not found"));

        mockMvc.perform(get("/inventoryApi/inventory/1"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Inventory not found: Inventory not found"));
    }

    @Test
    void deleteInventory_ShouldReturnSuccess_WhenDeleted() throws Exception {
        doNothing().when(inventoryService).deleteInventory(1);

        mockMvc.perform(delete("/inventoryApi/inventory/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("Inventory deleted successfully."));
    }

    @Test
    void deleteInventory_ShouldReturnNotFound_WhenInventoryNotFound() throws Exception {
        doThrow(new InventoryNotFoundException("Inventory not found"))
                .when(inventoryService).deleteInventory(1);

        mockMvc.perform(delete("/inventoryApi/inventory/1"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Inventory not found: Inventory not found"));
    }

    @Test
    void getAllInventories_ShouldReturnInventoryList() throws Exception {
        List<InventoryDto> inventories = Arrays.asList(new InventoryDto(1, "P001", 10), new InventoryDto(2, "P002", 20));
        when(inventoryService.getAllInventories()).thenReturn(inventories);

        mockMvc.perform(get("/inventoryApi/inventories"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[1].id").value(2));
    }
}