package com.fnb.order_service.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ItemRequest {

    private String productName;
    private Integer quantity;
    private Double price;
}