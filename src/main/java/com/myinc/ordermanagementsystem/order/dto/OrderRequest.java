package com.myinc.ordermanagementsystem.order.dto;

public record OrderRequest(
        Long productId,
        String username,
        int quantity
) {
}
