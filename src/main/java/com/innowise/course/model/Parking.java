package com.innowise.course.model;

import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Parking  {
    static final boolean[] SPACE = new boolean[2];
    static final Semaphore SEMAPHORE = new Semaphore(2, true);
    private final Lock lock = new ReentrantLock(false);
    private final TruckQueue truckQueue;
    private final Terminal terminal;


    public Parking(TruckQueue truckQueue, Terminal terminal) {
        this.truckQueue = truckQueue;
        this.terminal = terminal;
    }

    public void park(Truck truck) {
        lock.lock();
        try {
            SEMAPHORE.acquire();
            int placeNumber = -1;
            for (int i = 0; i < SPACE.length; i++) {
                if (!(SPACE[i])) {
                    SPACE[i] = true;
                    placeNumber = i;
                    System.out.println(Thread.currentThread().getName() + " Стал на парковку");
                    break;
                } else {
                    truckQueue.putOnQueue(truck);
                    System.out.println(Thread.currentThread().getName() + " В очереди");
                }
            }
            TimeUnit.SECONDS.sleep(3);
            SPACE[placeNumber] = false;
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            lock.unlock();
        }

    }

    public TruckQueue getTruckQueue() {
        return truckQueue;
    }

    public Terminal getTerminal() {
        return terminal;
    }
}
