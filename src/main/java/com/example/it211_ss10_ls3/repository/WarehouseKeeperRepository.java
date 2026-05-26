package com.example.it211_ss10_ls3.repository;

import com.example.it211_ss10_ls3.entity.WarehouseKeeper;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WarehouseKeeperRepository
        extends JpaRepository<WarehouseKeeper, Long> {
}