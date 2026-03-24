package com.fnb.order_service.dto;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderEvent {

    private Long orderId;
    private Long customerId;
    private String status;
    private List<ItemRequest> items;
}