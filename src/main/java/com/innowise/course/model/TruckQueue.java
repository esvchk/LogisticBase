package com.innowise.course.model;


import java.util.*;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class TruckQueue {

    private Queue<Truck> queue = new PriorityQueue<>(Comparator.comparing(Truck::hasPerishedProducts));
    private Lock lock = new ReentrantLock();

    public void putOnQueue(Truck truck) {
        lock.lock();
        try {
            queue.add(truck);
        } catch (ConcurrentModificationException e) {
            e.printStackTrace();
        } finally {
            lock.unlock();
        }
    }

    public Truck getFromQueue(){
        lock.lock();
        try {
            return queue.poll();
        } finally {
            lock.unlock();
        }
    }

}
