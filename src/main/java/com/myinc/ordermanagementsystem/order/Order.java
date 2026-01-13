package com.myinc.ordermanagementsystem.order;

import jakarta.persistence.*;

@Entity
@Table(name="orders")
public class Order {

    @Id
    @GeneratedValue
    private Long id;

    private Long productId;

    private String username;

    private int quantity;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;


    // getters and setters

    public Long getProductId(){
        return this.productId;
    }

    public void setProductId(Long productId){
        this.productId = productId;
    }

    public String getUsername(){
        return this.username;
    }

    public void setUsername(String username){
        this.username = username;
    }

    public int getQuantity(){
        return this.quantity;
    }

    public void setQuantity(int quantity){
        this.quantity = quantity;
    }

    public OrderStatus getStatus(){
        return this.status;
    }

    public void setStatus(OrderStatus status){
        this.status = status;
    }

}
