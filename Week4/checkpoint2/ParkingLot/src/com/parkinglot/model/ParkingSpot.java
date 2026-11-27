package com.parkinglot.model;

public class ParkingSpot {
    public enum Size {
        SMALL, MEDIUM, LARGE
    }

    private final String number;
    private final Size size;

    public ParkingSpot(String number, Size size) {
        this.number = number;
        this.size = size;
    }

    public String getNumber() {
        return number;
    }

    public Size getSize() {
        return size;
    }

    public boolean fits(Vehicle vehicle) {
        return size.compareTo(vehicle.getSize()) >= 0;
    }
}
