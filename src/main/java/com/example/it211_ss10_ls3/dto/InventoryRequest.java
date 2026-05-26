package com.example.it211_ss10_ls3.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InventoryRequest {

    private String sku;

    private Long quantity;

    private Long keeperId;
}