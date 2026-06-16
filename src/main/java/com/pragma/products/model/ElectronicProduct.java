package com.pragma.products.model;

public class ElectronicProduct extends Product {
    private String warrantyPeriod;

    public ElectronicProduct(String name, double price, int stock, String category, String warrantyPeriod) {
        super(name, price, stock, category);
        this.warrantyPeriod = warrantyPeriod;
    }

    public String getWarrantyPeriod() {
        return warrantyPeriod;
    }

    public void setWarrantyPeriod(String warrantyPeriod) {
        this.warrantyPeriod = warrantyPeriod;
    }
}