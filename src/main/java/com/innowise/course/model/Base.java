package com.innowise.course.model;


public final class Base {

    private static final Base INSTANCE = new Base();
    private TruckQueue queue;
    private Parking parking;

    private Base() {
        this.queue = new TruckQueue();
        this.parking = new Parking(queue);
    }

    public static Base getInstance() {
        return INSTANCE;
    }

    public Parking getParking() {
        return parking;
    }
}
