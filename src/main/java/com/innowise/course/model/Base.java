package com.innowise.course.model;

import java.util.concurrent.Semaphore;

public final class Base {

    private static final Base INSTANCE = new Base();

    private Base() {
    }

    public static Base getInstance() {
        return INSTANCE;
    }

}
