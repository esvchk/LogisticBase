package com.innowise.course.model;

import java.util.List;

public class Truck extends Thread{
    private String name;
    private List<Product> products;
    private boolean serviced;



    public Truck(String name, List<Product> products) {
        this.name = name;
        this.products = products;

    }

    @Override
    public void run(){
        Base.getInstance().getParking().park(this);
    }

    public List<Product> getProducts() {
        return products;
    }

    public boolean isServiced() {
        return serviced;
    }

    public void setServiced(boolean serviced) {
        this.serviced = serviced;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    @Override
    public String toString() {
        return "Truck{" +
                "name='" + name + '\'' +
                ", products=" + products +
                '}';
    }
}
