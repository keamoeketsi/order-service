package com.fnb.order_service.dto;

import lombok.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequest {

    private Long customerId;
    private List<ItemRequest> items;
}