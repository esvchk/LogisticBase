package com.innowise.course.model;

import java.util.ConcurrentModificationException;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class TruckQueue {

    private List<Truck> urgentService = new LinkedList<>();
    private List<Truck> normalService = new LinkedList<>();
    private Lock lock = new ReentrantLock();

    public void putOnQueue(Truck truck) {
        lock.lock();
        try {
            if (!truck.getProducts().isEmpty()) {
                boolean perishable = truck.getProducts().stream()
                        .anyMatch(product -> product.getProductType().isPerishable());
                if (perishable) {
                    urgentService.add(truck);
                } else {
                    normalService.add(truck);
                }
            }
        } catch (ConcurrentModificationException e) {
            e.printStackTrace();
        } finally {
            lock.unlock();
        }

    }

    public Truck getFromQueue(){
        if (urgentService.stream().findAny().isPresent()) {
          return urgentService.stream().findFirst().get();
        } else {
            return normalService.stream().findFirst().get();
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
