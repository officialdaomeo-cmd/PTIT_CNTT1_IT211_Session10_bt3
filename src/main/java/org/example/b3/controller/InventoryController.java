package org.example.b3.controller;

import lombok.RequiredArgsConstructor;

import org.example.b3.dto.InventoryDto;
import org.example.b3.entity.Product;
import org.example.b3.service.InventoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping("/import")
    public String importInventory(
            @RequestBody InventoryDto dto
    ) {

        inventoryService.importInventory(dto);

        return "Import success";
    }

    @PostMapping("/export")
    public String exportInventory(
            @RequestBody InventoryDto dto
    ) {

        inventoryService.exportInventory(dto);

        return "Export success";
    }

    @GetMapping("/low-stock")
    public List<Product> lowStock() {

        return inventoryService.lowStock();
    }
}
