package app.repository;

import app.model.Order;
import app.model.Product;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;

@Repository
@RequiredArgsConstructor
public class OrderRepository {
    private final OrderJpaRepository orderJpaRepository;

    public Optional<Order> findById(Long id) {
        return orderJpaRepository.findById(id);
    }

    public List<Order> findAll() {
        return orderJpaRepository.findAll();
    }

    public Order save(Order order) {
        completeOrder(order);
        return orderJpaRepository.save(order);
    }

    public void deleteById(Long id) {
        orderJpaRepository.deleteById(id);
    }

    public boolean existsById(Long id) {
        return orderJpaRepository.existsById(id);
    }

    private void completeOrder(Order order) {
        if (order.getCreatedAt() == null) order.setCreatedAt(Instant.now());
        List<Product> products = order.getProducts();
        BigDecimal totalCost = products == null ? BigDecimal.ZERO : products.stream()
                .map(Product::getPrice)
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        order.setTotalCost(totalCost);
    }
}
