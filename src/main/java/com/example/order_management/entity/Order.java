package com.example.order_management.entity;

import jakarta.persistence.*;

@Entity
@Table(name="orderheader")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    private String productName;
    private int quantity;
    private double price;

    public Order(){
    }
    public Order(long id, String productName, int quantity, double price) {
        this.id = id;
        this.productName = productName;
    }
    public long getId(){
        return id;
    }
    public String getProductName(){
        return productName;
    }
    public int getQuantity(){
        return quantity;
    }
    public double getPrice(){
        return price;
    }

    public void setId(long Id){
        this.id = Id;
    }
    public void setProductName(String ProductName){
        this.productName = ProductName;
    }
    public void setQuantity(int Quantity){
        this.quantity = Quantity;
    }
    public void setPrice(double Price){
        this.price = Price;
    }


}
