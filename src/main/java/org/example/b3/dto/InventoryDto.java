package org.example.b3.dto;

import lombok.Data;

@Data
public class InventoryDto {

    private String sku;

    private Long quantity;

    private Long keeperId;
}
