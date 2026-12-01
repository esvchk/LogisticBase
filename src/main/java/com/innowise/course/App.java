package com.innowise.course;


import com.innowise.course.model.Truck;

import java.util.concurrent.TimeUnit;

public class App {
    public static void main( String[] args ) throws InterruptedException {
        for (int i = 0; i < 20; i++) {
            new Thread(new Truck()).start();
            TimeUnit.MILLISECONDS.sleep(50);
        }
    }
}
