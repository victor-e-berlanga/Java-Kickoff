package com.parkinglot.model;

public class Car extends Vehicle {
    public Car(String plate) {
        super(plate);
    }

    @Override
    public ParkingSpot.Size getSize() {
        return ParkingSpot.Size.MEDIUM;
    }

    @Override
    public int getHourlyRate() {
        return 20;
    }
}
