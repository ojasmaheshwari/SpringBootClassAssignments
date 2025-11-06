package com.example.firstapp.models;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.Map;

public class ProductModel {
    private Long id;
    private String name;
    private double price;
    private String category;
    private String internalTokenDoNotTouch = "SECRET";

    public ProductModel() {}

    public ProductModel(final Long id, final String name, final double price, final String category)
    {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public Map<String, String> get()
    {
        return Map.of(
                "id", String.valueOf(this.id),
                "name", name,
                "price", String.valueOf(price),
                "category", category
        );
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getInternalTokenDoNotTouch() {
        return internalTokenDoNotTouch;
    }

    public void setInternalTokenDoNotTouch(final String internalTokenDoNotTouch) {
        this.internalTokenDoNotTouch = internalTokenDoNotTouch;
    }
}
