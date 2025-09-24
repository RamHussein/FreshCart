package com.FreshCart.FreshCart.services;

import com.FreshCart.FreshCart.entity.Order;
import com.FreshCart.FreshCart.request.OrderRequest;
import com.FreshCart.FreshCart.response.OrderResponse;

import java.util.List;

public interface OrderService {
    void submitOrder(OrderRequest orderRequest);
    List<OrderResponse>  getUserOrders();
}
