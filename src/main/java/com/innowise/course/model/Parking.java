package com.innowise.course.model;

import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;


public class Parking  {
    static final boolean[] SPACE = new boolean[2];
    static final Semaphore SEMAPHORE = new Semaphore(2, true);
    private final TruckQueue truckQueue;

    public Parking(TruckQueue truckQueue) {
        this.truckQueue = truckQueue;
    }

    public void park(Truck truck) {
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
        }

    }

    public TruckQueue getTruckQueue() {
        return truckQueue;
    }

}
