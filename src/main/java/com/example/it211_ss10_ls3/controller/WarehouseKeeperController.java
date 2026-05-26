package com.example.it211_ss10_ls3.controller;

import com.example.it211_ss10_ls3.dto.KeeperRequest;
import com.example.it211_ss10_ls3.entity.WarehouseKeeper;
import com.example.it211_ss10_ls3.service.WarehouseKeeperService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/keepers")
@RequiredArgsConstructor
public class WarehouseKeeperController {

    private final WarehouseKeeperService warehouseKeeperService;

    @PostMapping
    public WarehouseKeeper create(@RequestBody KeeperRequest request) {
        return warehouseKeeperService.create(request);
    }
}