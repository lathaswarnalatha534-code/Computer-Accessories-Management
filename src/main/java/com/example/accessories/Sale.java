package com.example.accessories;
import java.time.LocalDateTime;
public class Sale {
 private final String productName; private final int quantity; private final double total; private final LocalDateTime date=LocalDateTime.now();
 public Sale(String n,int q,double t){productName=n;quantity=q;total=t;} public String getProductName(){return productName;} public int getQuantity(){return quantity;} public double getTotal(){return total;} public LocalDateTime getDate(){return date;}
}
