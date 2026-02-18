package com.example.retailorder.exception;

//InsufficientStockException.java 
public class InsufficientStockException extends RuntimeException { 
 public InsufficientStockException(String message) { 
     super(message); 
 } 
} 

//GlobalExceptionHandler.java 
