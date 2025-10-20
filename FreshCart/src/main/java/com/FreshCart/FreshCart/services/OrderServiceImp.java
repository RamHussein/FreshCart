package com.FreshCart.FreshCart.services;

import com.FreshCart.FreshCart.entity.*;
import com.FreshCart.FreshCart.repository.CartRepository;
import com.FreshCart.FreshCart.repository.OrderRepository;
import com.FreshCart.FreshCart.repository.ShippingAddressRepository;
import com.FreshCart.FreshCart.request.OrderRequest;
import com.FreshCart.FreshCart.response.OrderItemResponse;
import com.FreshCart.FreshCart.response.OrderResponse;
import com.FreshCart.FreshCart.response.ShippingAddressResponse;
import com.FreshCart.FreshCart.util.FindAutheticatedUser;
import org.hibernate.annotations.ColumnTransformers;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderServiceImp implements OrderService {
    private final FindAutheticatedUser findAutheticatedUser;
    private final ShippingAddressRepository shippingAddressRepository;
    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;

    public OrderServiceImp(FindAutheticatedUser findAutheticatedUser, ShippingAddressRepository shippingAddressRepository, OrderRepository orderRepository, CartRepository cartRepository) {
        this.findAutheticatedUser = findAutheticatedUser;
        this.shippingAddressRepository = shippingAddressRepository;
        this.orderRepository = orderRepository;
        this.cartRepository = cartRepository;
    }

    @Override
    @Transactional

    public void submitOrder(OrderRequest orderRequest) {
        User user = findAutheticatedUser.getAuthenticatedUser();
        Cart cart = cartRepository.findByUserId(user.getId()).orElseThrow(() -> new RuntimeException("No cart found"));

        if (cart.getItems().isEmpty()) {
            throw new RuntimeException("Cart is empty, cannot submit order");
        }

        ShippingAddress shippingAddress = shippingAddressRepository.findByUserIdAndId(user.getId(), orderRequest.getShippingadressid()).orElseThrow(() -> new RuntimeException("No cart found"));
        Order order = new Order();
        order.setUser(user);
        order.setShippingAddress(shippingAddress);
        order.setPaymentMethod(orderRequest.getPaymentMethod());
        order.setDelivered(false);
        order.setPaid(false);

        BigDecimal total = BigDecimal.ZERO;

        for (CartItem cartItem : cart.getItems()) {
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(cartItem.getProduct());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(cartItem.getProduct().getPrice());
            order.getItems().add(orderItem);

            total = total.add(cartItem.getProduct().getPrice()
                    .multiply(BigDecimal.valueOf(cartItem.getQuantity())));

        }
        order.setTotalprice(total);
        orderRepository.save(order);
        cartRepository.delete(cart);


    }

    @Override
    @Transactional
    public List<OrderResponse> getUserOrders() {
        User user = findAutheticatedUser.getAuthenticatedUser();
        List<Order> orders = orderRepository.findByUserId(user.getId());

        if (orders.isEmpty()) {
            throw new RuntimeException("No orders found for this user");
        }

        return orders
                .stream()
                .map(order -> new OrderResponse(
                        order.getId(),
                        order.getTotalprice(),
                        order.isDelivered(),
                        order.isPaid(),
                        order.getPaymentMethod(),
                        new ShippingAddressResponse(
                                order.getShippingAddress().getId(),
                                order.getShippingAddress().getShippingAddress(),
                                order.getShippingAddress().getPhoneNumber(),
                                order.getShippingAddress().getCity(),
                                user.getUsername()
                        ),
                        order.getItems().stream()
                                .map(item -> new OrderItemResponse(
                                        item.getId(),
                                        item.getProduct().getTitle(),
                                        item.getQuantity(),
                                        item.getPrice()
                                ))
                                .toList()                ))
                .toList();
    }
}
