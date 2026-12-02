package com.innowise.course.model;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.*;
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
    private final Lock lock = new ReentrantLock(true);
    private final List<Terminal> terminals = new ArrayList<>();


    private Base() {
        queue = new TruckQueue();
    }


    public void tryToPark(Truck truck) {
        try {
            SEMAPHORE.acquire();
            for (int i = 0; i < SPACE.length; i++) {
                if (!(SPACE[i])) {
                    SPACE[i] = true;
                    logger.info("Truck {} took a place on parking", Thread.currentThread().getName());
                    break;
                } else {
                    queue.putOnQueue(truck);
                    logger.info("Parking is occupied, Truck {} took a place in queue",
                            Thread.currentThread().getName());
                }
            }
            tryToGetService(truck);
            clearSpace();
        } catch (InterruptedException e) {
            logger.error("Thread {} was interrupted", Thread.currentThread().getName(), e);
        }
    }

    public Terminal getFreeTerminal(){
        lock.lock();
        try {
            for (Terminal terminal : terminals){
                if (!terminal.isOccupied()) {
                    terminal.setOccupied(true);
                    return terminal;
                }
            }
            return null;
        } finally {
            lock.unlock();
        }
    }

    public void clearTerminal(Terminal terminal){
        lock.lock();
        try {
            terminal.setOccupied(false);
        } finally {
            lock.unlock();
        }
    }

    public void tryToGetService(Truck truck) {
        try {
            Terminal terminal;
            while ((terminal = getFreeTerminal()) == null){
                TimeUnit.SECONDS.sleep(2);
            }
            try {
                terminal.serviceTruck(truck);
            } finally {
                clearTerminal(terminal);
            }
        } catch (InterruptedException e) {
            logger.error("Thread was interrupted",e);
        }
    }

    public void clearSpace() {
        lock.lock();
        try {
            for (int i = 0; i < SPACE.length; i++) {
                if (SPACE[i]) {
                    SPACE[i] = false;
                    logger.info("Truck {}, left parking ", Thread.currentThread().getName());
                    break;
                }
            }
        } finally {
            lock.unlock();
        }
        SEMAPHORE.release();
    }

    public static Base getInstance() {
        return INSTANCE;
    }

    public TruckQueue getQueue() {
        return queue;
    }
}
