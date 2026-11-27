package com.parkinglot.model;

import java.time.Duration;
import java.time.LocalDateTime;

public class Payment {
    private final Ticket ticket;
    private final long amount;

    public Payment(Ticket ticket, LocalDateTime exitTime) {
        Duration stay = Duration.between(ticket.getEntryTime(), exitTime);
        if (stay.isNegative()) {
            throw new IllegalArgumentException("La salida no puede ser anterior a la entrada");
        }

        long hours = stay.toHours();
        if (!stay.minusHours(hours).isZero()) {
            hours++;
        }
        this.ticket = ticket;
        this.amount = Math.max(1, hours) * ticket.getVehicle().getHourlyRate();
    }

    public Ticket getTicket() {
        return ticket;
    }

    public long getAmount() {
        return amount;
    }
}
