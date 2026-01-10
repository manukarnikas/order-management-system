package com.myinc.ordermanagementsystem.user;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long>{

    // only id based methods are provided by default. U must declare not implement other methods you wish to use

    Optional<User> findByUsername(String username);
}
