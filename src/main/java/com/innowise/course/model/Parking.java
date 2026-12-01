package com.innowise.course.model;

import java.util.concurrent.Semaphore;

public class Parking extends Thread{

    static final boolean[] SPACE = new boolean[3];
    static final Semaphore SEMAPHORE = new Semaphore(3, true);

}
