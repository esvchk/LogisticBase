package com.innowise.course.model;

public enum ProductType {
    MILK(true),
    VEGETABLES(true),
    MEAT(true),
    FRUITS(true),
    ALCOHOL(false),
    SODA(false),
    CANNED_FOOD(false),
    SWEETS(false);


    private final boolean perishable;
    ProductType(boolean perishable) {
        this.perishable = perishable;
    }

    public boolean isPerishable() {
        return perishable;
    }
}
