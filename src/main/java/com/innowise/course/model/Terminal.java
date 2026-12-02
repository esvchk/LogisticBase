package com.innowise.course.model;

import com.innowise.course.parser.LineParser;

import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Terminal{

    private final LineParser parser;
    private final List<String> productsForLoading;
    private final Lock lock = new ReentrantLock(true);
    private boolean occupied;

    public Terminal(LineParser parser, List<String> productsForLoading) {
        this.parser = parser;
        this.productsForLoading = productsForLoading;
    }


    public void serviceTruck(Truck truck){
        lock.lock();
        try {
            if (truck.getProducts().isEmpty()) {
                List<Product> products = parser.parseProductsForLoad(productsForLoading);
                truck.setProducts(products);
            } else {
                List<Product> productsForRemove = truck.getProducts();
                productsForRemove.clear();
            }
            truck.setServiced(true);
        } finally {
            lock.unlock();
        }

    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }

    public boolean isOccupied() {
        return occupied;
    }
}
