package org.example.b3.controller;



import lombok.RequiredArgsConstructor;

import org.example.b3.entity.WarehouseKeeper;
import org.example.b3.repository.WarehouseKeeperRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/keepers")
public class WarehouseKeeperController {

    private final WarehouseKeeperRepository keeperRepository;

    @PostMapping
    public WarehouseKeeper save(
            @RequestBody WarehouseKeeper keeper
    ) {

        return keeperRepository.save(keeper);
    }
}
