package com.example.retailorder.repository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.retailorder.model.Order;
//import com.example.retailorder.model.Product;
@Repository 
public interface OrderRepository extends JpaRepository<Order, Long> { 
 
    List<Order> findByCustomerId(Long customerId); 
 
    List<Order> findByStatus(String status); 
 
    //List<Order> findByOrderDateBetween( 
        //LocalDateTime startDate, LocalDateTime endDate); 
 
    Optional<Order> findByOrderNumber(String orderNumber);

	List<Order> findByOrderDateBetween(LocalDateTime from, LocalDateTime to); 
} 
