package com.example.it211_ss10_ls3.service;

import com.example.it211_ss10_ls3.dto.KeeperRequest;
import com.example.it211_ss10_ls3.entity.WarehouseKeeper;
import com.example.it211_ss10_ls3.repository.WarehouseKeeperRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class WarehouseKeeperService {

    private final WarehouseKeeperRepository repository;

    public WarehouseKeeper create(KeeperRequest request) {

        WarehouseKeeper keeper = WarehouseKeeper.builder()
                .fullName(request.getFullName())
                .staffCode(request.getStaffCode())
                .build();

        log.info("Tạo nhân viên kho {}", request.getStaffCode());

        return repository.save(keeper);
    }
}