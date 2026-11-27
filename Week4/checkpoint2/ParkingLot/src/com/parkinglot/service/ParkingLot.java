package com.parkinglot.service;

import com.parkinglot.model.ParkingSpot;
import com.parkinglot.model.Payment;
import com.parkinglot.model.Ticket;
import com.parkinglot.model.Vehicle;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public class ParkingLot {
    private final List<ParkingSpot> spots;
    private final List<Ticket> activeTickets = new ArrayList<>();

    public ParkingLot(List<ParkingSpot> spots) {
        this.spots = new ArrayList<>(spots);
        this.spots.sort(Comparator.comparing(ParkingSpot::getSize));
    }

    public Ticket park(Vehicle vehicle, LocalDateTime entryTime) {
        if (findTicket(vehicle.getPlate()) != null) {
            throw new IllegalArgumentException("La placa ya está estacionada");
        }

        for (ParkingSpot spot : spots) {
            if (spot.fits(vehicle) && isAvailable(spot)) {
                Ticket ticket = new Ticket(vehicle, spot, entryTime);
                activeTickets.add(ticket);
                return ticket;
            }
        }
        throw new IllegalStateException("No hay un lugar disponible para " + vehicle.getPlate());
    }

    public Payment checkout(String plate, LocalDateTime exitTime) {
        Ticket ticket = findTicket(plate.trim().toUpperCase(Locale.ROOT));
        if (ticket == null) {
            throw new IllegalArgumentException("No hay un ticket activo para " + plate);
        }
        Payment payment = new Payment(ticket, exitTime);
        activeTickets.remove(ticket);
        return payment;
    }

    private Ticket findTicket(String plate) {
        for (Ticket ticket : activeTickets) {
            if (ticket.getVehicle().getPlate().equals(plate)) {
                return ticket;
            }
        }
        return null;
    }

    private boolean isAvailable(ParkingSpot spot) {
        for (Ticket ticket : activeTickets) {
            if (ticket.getSpot().getNumber().equals(spot.getNumber())) {
                return false;
            }
        }
        return true;
    }
}
