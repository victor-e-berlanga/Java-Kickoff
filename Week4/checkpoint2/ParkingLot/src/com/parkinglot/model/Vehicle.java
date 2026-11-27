package com.parkinglot.model;

import java.util.Locale;

public abstract class Vehicle {
    private final String plate;

    protected Vehicle(String plate) {
        if (plate == null || plate.trim().isEmpty()) {
            throw new IllegalArgumentException("La placa es obligatoria");
        }
        this.plate = plate.trim().toUpperCase(Locale.ROOT);
    }

    public String getPlate() {
        return plate;
    }

    public abstract ParkingSpot.Size getSize();

    public abstract int getHourlyRate();
}
