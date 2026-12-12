package com.example.accessories;
public class Product {
 private final int id; private final String name,category; private final double price; private int quantity;
 public Product(int id,String name,String category,double price,int quantity){this.id=id;this.name=name;this.category=category;this.price=price;this.quantity=quantity;}
 public int getId(){return id;} public String getName(){return name;} public String getCategory(){return category;} public double getPrice(){return price;} public int getQuantity(){return quantity;} public void setQuantity(int q){quantity=q;}
}
