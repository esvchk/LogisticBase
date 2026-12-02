package com.innowise.course.model;


import java.util.*;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class TruckQueue {

    private List<Truck> urgentService = new LinkedList<>();
    private List<Truck> normalService = new LinkedList<>();
    private Queue<Truck> queue = new PriorityQueue<>();
    private Lock lock = new ReentrantLock();

    public void putOnQueue(Truck truck) {
        lock.lock();
        try {
            boolean perishable = truck.getProducts().stream()
                    .anyMatch(product -> product.getProductType().isPerishable());
            if (perishable) {
                urgentService.add(truck);
            } else {
                normalService.add(truck);
            }

        } catch (ConcurrentModificationException e) {
            e.printStackTrace();
        } finally {
            lock.unlock();
        }
    }

    public Truck getFromQueue(){
        lock.lock();
        try {
            if (urgentService.stream().findAny().isPresent()) {
                return urgentService.removeFirst();
            } else {
                return normalService.removeFirst();
            }
        } finally {
            lock.lock();
        }
    }

    public List<Truck> getUrgentService() {
        return urgentService;
    }

    public List<Truck> getNormalService() {
        return normalService;
    }

    @Override
    public String toString() {
        return "TruckQueue{" +
                "urgentService=" + urgentService +
                ", normalService=" + normalService +
                '}';
    }
}
