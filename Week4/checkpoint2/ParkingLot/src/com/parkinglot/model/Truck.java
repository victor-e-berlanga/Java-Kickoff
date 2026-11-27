package com.parkinglot.model;

public class Truck extends Vehicle {
    public Truck(String plate) {
        super(plate);
    }

    @Override
    public ParkingSpot.Size getSize() {
        return ParkingSpot.Size.LARGE;
    }

    @Override
    public int getHourlyRate() {
        return 30;
    }
}
