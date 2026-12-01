package com.innowise.course.model;


public final class Base {

    private static final Base INSTANCE = new Base();
    private Parking parking;

    private Base() {
    }

    public static Base getInstance() {
        return INSTANCE;
    }

    public Parking getParking() {
        return parking;
    }
}
