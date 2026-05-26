package org.example.bai4;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Product {
    private Long productId;
    private String name;
    private double price;
    private int stock;
}
