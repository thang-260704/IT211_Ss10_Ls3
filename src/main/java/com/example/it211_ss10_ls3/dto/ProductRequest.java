package com.example.it211_ss10_ls3.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductRequest {

    private String name;

    private Long quantity;

    private String sku;
}