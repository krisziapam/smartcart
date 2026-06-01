package com.trustcart.service;

import com.trustcart.model.*;
import com.trustcart.repository.CustomerOrderRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

@Service
public class OrderService {

    private final CustomerOrderRepository orderRepository;
    private final CartService cartService;
    private final Random random = new Random();

    public OrderService(CustomerOrderRepository orderRepository, CartService cartService) {
        this.orderRepository = orderRepository;
        this.cartService = cartService;
    }

    @Transactional
    public CustomerOrder createOrder(HttpSession session, String fullName, String email, String phone,
                                     String shippingAddress, PaymentMethod paymentMethod, boolean ecoPackaging) {
        CartSummary summary = cartService.summarize(session, ecoPackaging);
        if (summary.getLines().isEmpty()) {
            throw new IllegalArgumentException("Cart is empty.");
        }

        CustomerOrder order = new CustomerOrder();
        order.setOrderCode(generateOrderCode());
        order.setFullName(fullName);
        order.setEmail(email);
        order.setPhone(phone);
        order.setShippingAddress(shippingAddress);
        order.setPaymentMethod(paymentMethod);
        order.setPaymentStatus(paymentMethod == PaymentMethod.CASH_ON_DELIVERY ? "Payment pending through Cash on Delivery" : "Paid successfully - DEMO ONLY");
        order.setOrderStatus(OrderStatus.PLACED);
        order.setEcoPackaging(ecoPackaging);
        order.setSubtotal(summary.getSubtotal());
        order.setShippingFee(summary.getShippingFee());
        order.setEcoPackagingFee(summary.getEcoPackagingFee());
        order.setDiscount(summary.getDiscount());
        order.setTotal(summary.getTotal());

        for (CartLine line : summary.getLines()) {
            order.addItem(new OrderItem(line.getProduct(), line.getQuantity()));
        }

        CustomerOrder saved = orderRepository.save(order);
        cartService.clear(session);
        return saved;
    }

    private String generateOrderCode() {
        String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        return "TC-" + date + "-" + (1000 + random.nextInt(9000));
    }
}
