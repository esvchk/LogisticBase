package com.innowise.course.model;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public final class Base {

    private static final Base INSTANCE = new Base();
    private static TruckQueue queue;
    private static final boolean[] SPACE = new boolean[2];
    private static final Semaphore SEMAPHORE = new Semaphore(2, true);
    private final Logger logger = LogManager.getLogger(Base.class);
    private final Lock lock = new ReentrantLock(false);
    private Terminal terminal;

    private Base() {
        queue = new TruckQueue();
    }


    public void tryToPark(Truck truck) {
        try {
            SEMAPHORE.acquire();
            int placeNumber = -1;
            for (int i = 0; i < SPACE.length; i++) {
                if (!(SPACE[i])) {
                    SPACE[i] = true;
                    placeNumber = i;
                    logger.info("Truck {} took a place on parking",Thread.currentThread().getName());
                    break;
                } else {
                    queue.putOnQueue(truck);
                    logger.info("Parking is occupied, Truck {} took a place in queue",
                            Thread.currentThread().getName());
                }
            }
            TimeUnit.SECONDS.sleep(3);
            SPACE[placeNumber] = false;
        } catch (InterruptedException e) {
            logger.error("Thread {} was interrupted",Thread.currentThread().getName(),e);
        }

    }

    public static Base getInstance() {
        return INSTANCE;
    }

    public TruckQueue getQueue(){
        return queue;
    }
}
