package com.myinc.ordermanagementsystem.user;

import com.myinc.ordermanagementsystem.user.dto.ChangePasswordRequest;
import com.myinc.ordermanagementsystem.user.dto.CreateUserRequest;
import com.myinc.ordermanagementsystem.user.dto.UpdateUserProfileRequest;
import com.myinc.ordermanagementsystem.user.dto.UserResponse;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // self-service

    public UserResponse updateProfile(String currentUsername, UpdateUserProfileRequest updateProfile){
        User user = this.findByUsername(currentUsername);
        user.setUsername(updateProfile.username());
        this.userRepository.save(user);
        return this.toResponse(user);
    }

    public void changePassword(String username, ChangePasswordRequest request){
        User user = findByUsername(username);
        if(!passwordEncoder.matches(request.currentPassword(), user.getPassword())){
           throw new RuntimeException("Current Password is incorrect!");
        }
        user.setPassword(request.newPassword());
        this.userRepository.save(user);
    }

    // admin operations

    public List<UserResponse> getAllUsers(){
        return this.userRepository.findAll()
                .stream()
                .map(this::toResponse)                //  :: is method reference. can be expanded as lambda .map(user -> this.toResponse(user))
                .toList();
    }

    public UserResponse createUser(CreateUserRequest request){
        User user = new User();
        user.setUsername(request.username());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRole(request.role());
        this.userRepository.save(user);
        return this.toResponse(user);
    }

    public void deleteUser(Long id){
        this.userRepository.deleteById(id);
    }

    // helpers

    private UserResponse toResponse(User user){
        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getRole()
        );
    }

    public User findByUsername(String username){
        return this.userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}
