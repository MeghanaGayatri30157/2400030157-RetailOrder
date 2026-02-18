package com.example.retailorder.repository;



import com.example.retailorder.model.OrderItem;
import com.example.retailorder.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    List<OrderItem> findByProduct(Product product);

    List<OrderItem> findByOrderId(Long orderId);
}