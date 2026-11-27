package com.parkinglot.model;

public class Motorcycle extends Vehicle {
    public Motorcycle(String plate) {
        super(plate);
    }

    @Override
    public ParkingSpot.Size getSize() {
        return ParkingSpot.Size.SMALL;
    }

    @Override
    public int getHourlyRate() {
        return 10;
    }
}
