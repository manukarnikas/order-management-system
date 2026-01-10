package com.myinc.ordermanagementsystem.user.dto;

import com.myinc.ordermanagementsystem.user.Role;

public record CreateUserRequest(
        String username,
        String password,
        Role role
){ }
