package com.innowise.course.model;

import com.innowise.course.parser.LineParser;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Terminal{

    private final LineParser parser;
    private final List<String> productsForLoading;
    private final Lock lock = new ReentrantLock(true);
    private boolean occupied;
    private final Logger logger = LogManager.getLogger(Terminal.class);

    public Terminal(LineParser parser, List<String> productsForLoading) {
        this.parser = parser;
        this.productsForLoading = productsForLoading;
    }


    public void serviceTruck(Truck truck){
        logger.info("Truck {} , arrived in terminal ",truck);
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
            logger.info("Truck {} has been serviced",truck);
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
