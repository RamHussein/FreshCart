package com.FreshCart.FreshCart.controller;

import com.FreshCart.FreshCart.entity.Order;
import com.FreshCart.FreshCart.request.OrderRequest;
import com.FreshCart.FreshCart.response.OrderResponse;
import com.FreshCart.FreshCart.services.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/submitOrder")
    private String submitOrder(@RequestBody OrderRequest orderRequest){
        orderService.submitOrder(orderRequest);
        return "Order is submittedd successfully";
    }


    @GetMapping("/getUserOrders")
    private List<OrderResponse> getOrders(){
     return   orderService.getUserOrders();
    }

}
