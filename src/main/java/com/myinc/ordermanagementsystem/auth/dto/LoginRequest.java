package com.myinc.ordermanagementsystem.auth.dto;

public record LoginRequest(
        String username,
        String password
){
}
