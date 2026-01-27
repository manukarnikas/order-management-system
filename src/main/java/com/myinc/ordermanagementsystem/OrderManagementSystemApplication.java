package com.myinc.ordermanagementsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class OrderManagementSystemApplication {

    public static void main(String[] args) {
        System.out.println("APP STARTED");
        SpringApplication.run(OrderManagementSystemApplication.class, args);
    }

}
