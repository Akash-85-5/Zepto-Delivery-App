package com.example.zepto;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "products")
public class Product {

    @PrimaryKey
    @NonNull
    private String name;
    private String imageUrl;
    private String price;
    private String mrp;
    private String quantity;
    private String description;

    public Product() {
    }

    public Product(String name,String imageUrl,String price,String mrp,String quantity, String description){
        this.name=name;
        this.imageUrl=imageUrl;
        this.price=price;
        this.mrp=mrp;
        this.quantity=quantity;
        this.description = description;
    }

    @NonNull
    public String getName() {
        return name;
    }

    public String getImageUrl() {
        return imageUrl;
    }
    public String getPrice() {
        return price;
    }

    public String getMrp() {
        return mrp;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setName(@NonNull String name) {
        this.name = name;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public void setMrp(String mrp) {
        this.mrp = mrp;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
