package com.innowise.course.model;

import java.util.LinkedList;
import java.util.List;

public class TruckQueue {

    private List<Truck> urgentService = new LinkedList<>();
    private List<Truck> normalService = new LinkedList<>();

    public void arrive(Truck truck){
        boolean perishable = truck.getProducts().stream()
                .findAny().get().getProductType().isPerishable();
        if (perishable) {
            urgentService.add(truck);
        } else {
            normalService.add(truck);
        }
    }

    @Override
    public String toString() {
        return "TruckQueue{" +
                "urgentService=" + urgentService +
                ", normalService=" + normalService +
                '}';
    }
}
