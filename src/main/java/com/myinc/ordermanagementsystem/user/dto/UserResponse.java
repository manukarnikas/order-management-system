package com.myinc.ordermanagementsystem.user.dto;

import com.myinc.ordermanagementsystem.user.Role;

public record UserResponse (
        Long id,
        String username,
        Role role
){ }
