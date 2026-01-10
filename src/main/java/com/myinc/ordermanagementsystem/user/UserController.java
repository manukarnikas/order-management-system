package com.myinc.ordermanagementsystem.user;

import com.myinc.ordermanagementsystem.user.dto.UpdateUserProfileRequest;
import com.myinc.ordermanagementsystem.user.dto.UserResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@PreAuthorize("hasRole('USER')")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @PutMapping("/update-profile")
    public UserResponse updateProfile(Authentication authentication, @RequestBody UpdateUserProfileRequest updateProfile){
        return this.userService.updateProfile(authentication.getName(),updateProfile);
    }
}
