package com.myinc.ordermanagementsystem.order;

import com.myinc.ordermanagementsystem.order.dto.OrderRequest;
import com.myinc.ordermanagementsystem.order.dto.OrderResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/order")
@PreAuthorize("hasRole('USER')")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService){
        this.orderService = orderService;
    }

    @PostMapping("/atomic")
    public OrderResponse placeOrder(@RequestBody OrderRequest request){
        return this.orderService.placeOrder(request.productId(), request.username(), request.quantity());
    }

    @PostMapping("/optimistic-locking")
    public OrderResponse placeOrderOptimisticLocking(@RequestBody OrderRequest request){
        return this.orderService.placeOrderOptimisticLocking(request.productId(), request.username(), request.quantity());
    }

    @PostMapping("/pessimistic-locking")
    public OrderResponse placeOrderPessimisticLocking(@RequestBody OrderRequest request){
        return this.orderService.placeOrderPessimisticLocking(request.productId(), request.username(), request.quantity());
    }



}
