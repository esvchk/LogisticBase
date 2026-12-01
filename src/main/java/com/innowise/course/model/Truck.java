package com.innowise.course.model;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Truck extends Thread{
    private String name;
    private boolean isServiced;
    private List<Product> products;
    private final Lock lock = new ReentrantLock(true);

    public Truck(String name, List<Product> products, boolean isServiced) {
        this.name = name;
        this.products = products;
        this.isServiced = isServiced;
    }

    public boolean isServiced() {
        return isServiced;
    }

    @Override
    public void run() {
        lock.lock();
        try {
            Parking.SEMAPHORE.acquire();
            int placeNumber = -1;
            for (int i = 0; i < Parking.SPACE.length; i++) {
                if (!(Parking.SPACE[i])) {
                    Parking.SPACE[i] = true;
                    placeNumber = i;
                    System.out.println(Thread.currentThread().getName() + " Стал на парковку");
                    break;
                } else {
                    System.out.println(Thread.currentThread().getName() + " В очереди");
                }
            }
            TimeUnit.SECONDS.sleep(3);
            Parking.SPACE[placeNumber] = false;
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            lock.unlock();
        }
    }

    public boolean checkIsPerishable(List<Product> products){
        if (!products.isEmpty()) {
            return false;
        } else {
            return false;
        }
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setServiced(boolean serviced) {
        isServiced = serviced;
    }

    @Override
    public String toString() {
        return "Truck{" +
                "name='" + name + '\'' +
                ", isServiced=" + isServiced +
                ", products=" + products +
                '}';
    }
}
