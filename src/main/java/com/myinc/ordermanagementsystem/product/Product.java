package com.myinc.ordermanagementsystem.product;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name="products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String description;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(nullable = false)
    private Integer stock;

//    @Version
//    private Long version;                 /* Optimistic locking */

    // getters and setters

    public String getName() {
        return this.name;
    }
    public void setName(String name){
        this.name = name;
    }

    public String getDescription(){
        return this.description;
    }
    public void setDescription(String description){
        this.description = description;
    }

    public BigDecimal getPrice() {
        return this.price;
    }
    public void setPrice(BigDecimal price){
        this.price = price;
    }

    public Integer getStock() {
        return this.stock;
    }
    public void setStock(Integer stock){
        this.stock = stock;
    }

}
