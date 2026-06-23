package com.example.hrm.baith5.service;

import com.example.hrm.baith5.entity.Order;
import com.example.hrm.baith5.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final OrderRepository orderRepository;

    public BigDecimal getRevenueReport(String type) {
        List<Order> orders = orderRepository.findAll();
        LocalDateTime now = LocalDateTime.now();

        return orders.stream()
                .filter(order -> "DELIVERED".equals(order.getStatus()))
                .filter(order -> {
                    if ("day".equalsIgnoreCase(type)) {
                        return order.getCreatedDate().toLocalDate().isEqual(now.toLocalDate());
                    } else if ("month".equalsIgnoreCase(type)) {
                        return order.getCreatedDate().getMonth() == now.getMonth() && order.getCreatedDate().getYear() == now.getYear();
                    } else if ("year".equalsIgnoreCase(type)) {
                        return order.getCreatedDate().getYear() == now.getYear();
                    }
                    return false;
                })
                .map(Order::getTotalMoney)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}