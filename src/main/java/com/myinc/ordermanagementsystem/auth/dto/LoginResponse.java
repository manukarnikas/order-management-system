package com.myinc.ordermanagementsystem.auth.dto;

public record LoginResponse(
        String username,
        String token
) {
}
