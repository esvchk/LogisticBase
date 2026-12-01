package com.innowise.course.model;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Terminal extends Thread{

    private Lock lock = new ReentrantLock();
    private Truck truck;


    public void load(Truck truck){

    }

    public void unload(Truck truck){

    }



    @Override
    public void run() {

    }




}
