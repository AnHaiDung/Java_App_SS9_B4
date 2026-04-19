package com.demo.ss9_b4.model;

import java.util.Scanner;

public class ShopDTO {
    private String fullName;
    private String email;
    private String shopName;
    private String category;

    public ShopDTO() {
    }

    public ShopDTO(String fullName, String email, String shopName, String category) {
        this.fullName = fullName;
        this.email = email;
        this.shopName = shopName;
        this.category = category;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getShopName() {
        return shopName;
    }

    public void setShopName(String shopName) {
        this.shopName = shopName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
