package com.innowise.course.model;


import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class TruckQueue {

    private Queue<Truck> queue = new PriorityQueue<>(Comparator.comparing(Truck::hasPerishedProducts).reversed());
    private Lock lock = new ReentrantLock();

    public void putOnQueue(Truck truck) {
        lock.lock();
        try {
            queue.add(truck);
        } finally {
            lock.unlock();
        }
    }

    public boolean contains(Truck truck){
        lock.lock();
        try {
            return queue.contains(truck);
        } finally {
            lock.unlock();
        }

    }


    public Truck getFirstTruck(){
        lock.lock();
        try{
            return queue.peek();
        } finally {
            lock.unlock();
        }
    }

    public boolean isEmpty(){
        return queue.isEmpty();
    }

    public void removeFromQueue(Truck truck) {
        lock.lock();
        try {
            queue.remove(truck);
        } finally {
            lock.unlock();
        }
    }

    @Override
    public String toString() {
        return "TruckQueue{" +
                "queue=" + queue +
                '}';
    }
}
