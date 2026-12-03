package com.innowise.course.model;


import com.innowise.course.parser.LineParser;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public final class Base {

    private static Base INSTANCE;
    private static TruckQueue queue;
    private static final boolean[] space = new boolean[3];
    private static final Semaphore semaphore = new Semaphore(3, true);
    private final Logger logger = LogManager.getLogger(Base.class);
    private static final Lock lock = new ReentrantLock(true);
    private final List<Terminal> terminals = new ArrayList<>();


    private Base() {
        queue = new TruckQueue();
    }

    public void init(LineParser parser, List<String> productsForLoad) {
        for (int i = 0; i < 3; i++) {
            terminals.add(new Terminal(parser, productsForLoad));
        }
    }


    public void tryToPark(Truck truck) {
        try {
            lock.lock();
            try{
                if (semaphore.availablePermits() == 0 && !queue.contains(truck)) {
                    queue.putOnQueue(truck);
                    logger.info("Parking is full, Truck {} took a place in queue ", truck);
                }
            } finally {
                lock.unlock();
            }
            semaphore.acquire();
                if (queue.contains(truck)) {
                    Truck firstInQueue = queue.getFirstTruck();
                    if (firstInQueue != null && firstInQueue != truck) {
                        semaphore.release();
                        TimeUnit.MILLISECONDS.sleep(50);
                        tryToPark(truck);
                        return;
                    }
                }

            lock.lock();
            try {
                for (int i = 0; i < space.length; i++) {
                    if (!(space[i])) {
                        space[i] = true;
                        queue.removeFromQueue(truck);
                        logger.info("Truck {} took a place on parking", truck);
                        break;
                    }
                }
            } finally {
                lock.unlock();
            }

            goToService(truck);
            clearParkingPlace();

            logger.info("Truck {}, left parking ", truck);
        } catch (InterruptedException e) {
            logger.error("Thread {} was interrupted", Thread.currentThread().getName(), e);
        }
    }

    private void goToService(Truck truck) {
        try {
            Terminal terminal;
            while ((terminal = getFreeTerminal()) == null) {
                TimeUnit.MILLISECONDS.sleep(50);
            }
            try {
                logger.info("Terminal was occupied by truck {}",truck);
                terminal.serviceTruck(truck);
            } finally {
                clearTerminal(terminal);
            }
        } catch (InterruptedException e) {
            logger.error("Thread was interrupted", e);
        }
    }

    public Terminal getFreeTerminal() {
        lock.lock();
        try {
            for (Terminal terminal : terminals) {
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

    public void clearTerminal(Terminal terminal) {
        lock.lock();
        try {
            terminal.setOccupied(false);
        } finally {
            lock.unlock();
        }
    }

    public void clearParkingPlace() {
        lock.lock();
        try {
            for (int i = 0; i < space.length; i++) {
                if (space[i]) {
                    space[i] = false;
                    break;
                }
            }
        } finally {
            lock.unlock();
        }
        semaphore.release();
    }


    public static Base getInstance() {
        if (INSTANCE == null) {
            lock.lock();
            try{
                if (INSTANCE == null) {
                    INSTANCE = new Base();
                }
            } finally {
                lock.unlock();
            }
        }
        return INSTANCE;
    }

    public static TruckQueue getQueue() {
        return queue;
    }


}
