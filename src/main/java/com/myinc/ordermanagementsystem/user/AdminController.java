package com.myinc.ordermanagementsystem.user;

import com.myinc.ordermanagementsystem.user.dto.CreateUserRequest;
import com.myinc.ordermanagementsystem.user.dto.UserResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/users")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final UserService userService;

    public AdminController(UserService userService){
        this.userService = userService;
    }

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping
    public List<UserResponse> getAllUsers(){
        return this.userService.getAllUsers();
    }

    @PostMapping
    public UserResponse createUser(@RequestBody CreateUserRequest request){
        return this.userService.createUser(request);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id){
        this.userService.deleteUser(id);
    }
}
