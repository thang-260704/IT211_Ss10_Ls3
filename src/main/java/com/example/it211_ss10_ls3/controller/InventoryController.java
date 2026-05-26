package com.example.it211_ss10_ls3.controller;

import com.example.it211_ss10_ls3.dto.InventoryRequest;
import com.example.it211_ss10_ls3.entity.Product;
import com.example.it211_ss10_ls3.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping("/import")
    public String importProduct(@RequestBody InventoryRequest request) {

        inventoryService.importProduct(request);

        return "Import thành công";
    }

    @PostMapping("/export")
    public String exportProduct(@RequestBody InventoryRequest request) {

        inventoryService.exportProduct(request);

        return "Export thành công";
    }

    @GetMapping("/low-stock")
    public List<Product> lowStock() {

        return inventoryService.lowStock();
    }
}