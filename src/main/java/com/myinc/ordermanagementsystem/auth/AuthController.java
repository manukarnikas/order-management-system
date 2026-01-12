package com.myinc.ordermanagementsystem.auth;

import com.myinc.ordermanagementsystem.auth.dto.LoginRequest;
import com.myinc.ordermanagementsystem.auth.dto.LoginResponse;
import com.myinc.ordermanagementsystem.user.UserService;
import com.myinc.ordermanagementsystem.user.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final JWTService jwtService;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public AuthController(JWTService jwtService, UserService userService, PasswordEncoder passwordEncoder){
        this.jwtService = jwtService;
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request){
        User user = this.userService.findByUsername(request.username());
        if(!passwordEncoder.matches(request.password(),user.getPassword())){
            throw new RuntimeException("Invalid credentials");
        }
        String token =  jwtService.generateToken(user);
        return new LoginResponse(user.getUsername(), token);
    }
}
