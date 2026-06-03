package org.example.b3.service;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.example.b3.dto.InventoryDto;
import org.example.b3.entity.Product;
import org.example.b3.entity.WarehouseKeeper;
import org.example.b3.repository.ProductRepository;
import org.example.b3.repository.WarehouseKeeperRepository;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryService {

    private final ProductRepository productRepository;

    private final WarehouseKeeperRepository keeperRepository;

    @Transactional
    public void importInventory(InventoryDto dto) {

        WarehouseKeeper keeper = keeperRepository
                .findById(dto.getKeeperId())
                .orElseThrow(() -> {
                    log.warn("Keeper not found");
                    return new RuntimeException("Keeper not found");
                });

        Product product = productRepository.findBySku(dto.getSku());

        if (product == null) {
            log.warn("SKU not found");
            throw new RuntimeException("SKU not found");
        }

        productRepository.importProduct(
                dto.getSku(),
                dto.getQuantity()
        );

        log.info(
                "Keeper {} imported {} items",
                keeper.getFullName(),
                dto.getQuantity()
        );
    }

    @Transactional
    public void exportInventory(InventoryDto dto) {

        try {

            WarehouseKeeper keeper = keeperRepository
                    .findById(dto.getKeeperId())
                    .orElseThrow(() -> {
                        log.warn("Keeper not found");
                        return new RuntimeException("Keeper not found");
                    });

            Product product = productRepository.findBySku(dto.getSku());

            if (product == null) {
                log.warn("SKU not found");
                throw new RuntimeException("SKU not found");
            }

            if (product.getQuantity() < dto.getQuantity()) {

                log.warn(
                        "Export quantity exceeds stock. Current={}, Request={}",
                        product.getQuantity(),
                        dto.getQuantity()
                );

                throw new IllegalArgumentException(
                        "Số lượng xuất hàng vượt quá tồn kho hiện tại!"
                );
            }

            productRepository.exportProduct(
                    dto.getSku(),
                    dto.getQuantity()
            );

            log.info(
                    "Keeper {} exported {} items",
                    keeper.getFullName(),
                    dto.getQuantity()
            );

        } catch (DataAccessException e) {

            log.error("Database error", e);

            throw e;
        }
    }

    public List<Product> lowStock() {

        return productRepository.findByQuantityLessThan(5L);
    }
}
