package com.myinc.ordermanagementsystem.order;

import com.myinc.ordermanagementsystem.order.dto.OrderResponse;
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

    /** -- Atomic update -- **/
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
    /** -- End Atomic update -- **/
}
