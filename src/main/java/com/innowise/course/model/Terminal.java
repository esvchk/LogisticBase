package com.innowise.course.model;

import com.innowise.course.parser.LineParser;

import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Terminal extends Thread {

    private final LineParser parser;
    private final List<String> productsForLoading;
    private final Lock lock = new ReentrantLock(false);

    public Terminal(LineParser parser, List<String> productsForLoading) {
        this.parser = parser;
        this.productsForLoading = productsForLoading;
    }

    @Override
    public void run() {
        if (!Base.getInstance().getQueue().getUrgentService().isEmpty()) {
            Truck perishableTruck = Base.getInstance().getQueue().getFromQueue();
            serviceTruck(perishableTruck);
        } else {
            Truck normalTruck = Base.getInstance().getQueue().getFromQueue();
            serviceTruck(normalTruck);
        }
    }

    public void serviceTruck(Truck truck){
        lock.lock();
        if (truck.getProducts().isEmpty()) {
            List<Product> products = parser.parseProductsForLoad(productsForLoading);
            truck.setProducts(products);
            truck.setServiced(true);
        } else {
            List<Product> productsForRemove = truck.getProducts();
            truck.getProducts().removeAll(productsForRemove);
            truck.setServiced(true);
        }
        lock.unlock();
    }

}
