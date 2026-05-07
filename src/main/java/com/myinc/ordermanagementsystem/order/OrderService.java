package com.myinc.ordermanagementsystem.order;

import com.myinc.ordermanagementsystem.order.dto.OrderResponse;
import com.myinc.ordermanagementsystem.product.Product;
import com.myinc.ordermanagementsystem.product.ProductRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderService(
            OrderRepository orderRepository,
            ProductRepository productRepository
    ){
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    /** -- Atomicity -- **/
    @Transactional
    public OrderResponse placeOrder(Long productId, String username, int quantity){
        int updated = this.productRepository.decrementStockIfAvailable(productId,quantity);

        Order order = new Order();
        order.setProductId(productId);
        order.setUsername(username);
        order.setQuantity(quantity);

        if(updated == 0){
            order.setStatus(OrderStatus.FAILED);
            this.orderRepository.save(order);
            return new OrderResponse("Order creation Failed: Out of Stock");
        }
        order.setStatus(OrderStatus.CREATED);
        this.orderRepository.save(order);
        return new OrderResponse("Order Created Successfully!");
    }
    /** -- End Atomicity
     *  -- **/


    /** -- Optimistic Locking -- **/
    @Transactional
    public OrderResponse placeOrderOptimisticLocking(Long productId, String username, int quantity){
        Product product =  this.productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Order order = new Order();
        order.setProductId(productId);
        order.setUsername(username);
        order.setQuantity(quantity);

        if(product.getStock()<quantity){
            order.setStatus(OrderStatus.FAILED);
            this.orderRepository.save(order);
            return new OrderResponse("Order creation Failed: Out of Stock");
        }
        product.setStock(product.getStock()-quantity);    // locked only when product is updated

        try{
            this.productRepository.save(product);
        }catch(Exception e){
            return new OrderResponse("Version Conflict error"+e.getMessage());
        }

        order.setStatus(OrderStatus.CREATED);
        this.orderRepository.save(order);
        return new OrderResponse("Order Created Successfully!");

    }
    /*** -- end optimistic locking -- **/

    /** -- Pessimistic Locking -- **/
    @Transactional
    public OrderResponse placeOrderPessimisticLocking(Long productId, String username, int quantity){
        Product product =  this.productRepository.findByIdPessimisticLocking(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Order order = new Order();
        order.setProductId(productId);
        order.setUsername(username);
        order.setQuantity(quantity);

        if(product.getStock()<quantity){
            order.setStatus(OrderStatus.FAILED);
            this.orderRepository.save(order);
            return new OrderResponse("Order creation Failed: Out of Stock");
        }
        product.setStock(product.getStock()-quantity);    // locked only when product is updated
        this.productRepository.save(product);

        order.setStatus(OrderStatus.CREATED);
        this.orderRepository.save(order);
        return new OrderResponse("Order Created Successfully!");

    }
    /*** -- end pessimistic locking -- **/
}
