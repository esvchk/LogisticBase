package com.innowise.course.model;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

public class Truck extends Thread{
    private String name;
    private List<Product> products;
    private boolean serviced;
    private final Logger logger = LogManager.getLogger(Truck.class);
    private boolean hasPerishedProducts;

    public Truck(String name, List<Product> products) {
        this.name = name;
        this.products = products;
    }

    @Override
    public void run(){
        logger.info("Truck {} arrived on Base",Thread.currentThread().getName());
        Base.getInstance().tryToPark(this);
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setServiced(boolean serviced) {
        this.serviced = serviced;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public boolean hasPerishedProducts() {
        hasPerishedProducts = products.stream().anyMatch(product -> product.getProductType().isPerishable());
        return hasPerishedProducts;
    }

    @Override
    public String toString() {
        return "Truck{" +
                "name='" + name + '\'' +
                ", products=" + products +
                '}';
    }
}
