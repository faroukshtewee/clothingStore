package com.example.clothing.store.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "shoes")
public class Shoes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Long id;
    @Column(nullable = false)
    private String brand;
    @Column(nullable = false)
    private int size;
    @Column(nullable = false)
    private String color;
    @Column(nullable = false)
    private int quantity;

    public Shoes() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Shoes(Long id, String brand, int size, String color, int quantity) {
        this.id = id;
        this.brand = brand;
        this.size = size;
        this.color = color;
        this.quantity = quantity;
    }
}
