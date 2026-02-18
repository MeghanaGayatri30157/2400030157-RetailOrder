package com.example.retailorder.dto;

import java.util.List;

public class OrderRequestDto { 
	 
    private Long customerId; 
    private String shippingAddress; 
    private String paymentMode; 
    private List<OrderItemRequestDto> items; 
 
    public OrderRequestDto() {} 
 
    public Long getCustomerId() { return customerId; } 
    public void setCustomerId(Long id) { this.customerId = id; } 
    public String getShippingAddress() { return shippingAddress; } 
    public void setShippingAddress(String a) { this.shippingAddress = a; } 
    public String getPaymentMode() { return paymentMode; } 
    public void setPaymentMode(String m) { this.paymentMode = m; } 
    public List<OrderItemRequestDto> getItems() { return items; } 
    public void setItems(List<OrderItemRequestDto> i) { this.items = i; } 
} 
 

