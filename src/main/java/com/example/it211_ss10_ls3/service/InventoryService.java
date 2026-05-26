package com.example.it211_ss10_ls3.service;

import com.example.it211_ss10_ls3.dto.InventoryRequest;
import com.example.it211_ss10_ls3.entity.Product;
import com.example.it211_ss10_ls3.repository.ProductRepository;
import com.example.it211_ss10_ls3.repository.WarehouseKeeperRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class InventoryService {

    private final ProductRepository productRepository;
    private final WarehouseKeeperRepository keeperRepository;

    @Transactional
    public void importProduct(InventoryRequest request) {

        Product product = productRepository.findBySku(request.getSku())
                .orElseThrow(() -> {
                    log.warn("Không tìm thấy SKU {}", request.getSku());
                    return new IllegalArgumentException("SKU không tồn tại");
                });

        keeperRepository.findById(request.getKeeperId())
                .orElseThrow(() -> {
                    log.warn("Không tìm thấy nhân viên kho {}", request.getKeeperId());
                    return new IllegalArgumentException("Keeper không tồn tại");
                });

        product.setQuantity(product.getQuantity() + request.getQuantity());

        productRepository.save(product);

        log.info("Nhập kho SKU {} số lượng {}",
                request.getSku(),
                request.getQuantity());
    }

    @Transactional
    public void exportProduct(InventoryRequest request) {

        try {

            Product product = productRepository.findBySku(request.getSku())
                    .orElseThrow(() -> {
                        log.warn("Không tìm thấy SKU {}", request.getSku());
                        return new IllegalArgumentException("SKU không tồn tại");
                    });

            if (product.getQuantity() < request.getQuantity()) {

                log.warn("Xuất quá tồn kho SKU {}", request.getSku());

                throw new IllegalArgumentException(
                        "Số lượng xuất hàng vượt quá tồn kho hiện tại!"
                );
            }

            int updated = productRepository.exportProduct(
                    request.getSku(),
                    request.getQuantity()
            );

            if (updated == 0) {
                throw new RuntimeException("Export thất bại");
            }

            log.info("Xuất kho SKU {} số lượng {}",
                    request.getSku(),
                    request.getQuantity());

        } catch (DataAccessException e) {

            log.error("Lỗi DB khi export kho", e);

            throw e;
        }
    }

    public List<Product> lowStock() {

        log.info("Kiểm kê kho");

        return productRepository.findByQuantityLessThan(5L);
    }
}