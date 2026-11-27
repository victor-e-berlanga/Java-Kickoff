import com.parkinglot.model.Car;
import com.parkinglot.model.Motorcycle;
import com.parkinglot.model.ParkingSpot;
import com.parkinglot.model.Payment;
import com.parkinglot.model.Ticket;
import com.parkinglot.model.Truck;
import com.parkinglot.service.ParkingLot;

import java.time.LocalDateTime;
import java.util.Arrays;

public class App {
    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot(Arrays.asList(
                new ParkingSpot("A1", ParkingSpot.Size.SMALL),
                new ParkingSpot("A2", ParkingSpot.Size.MEDIUM),
                new ParkingSpot("A3", ParkingSpot.Size.LARGE)));
        LocalDateTime entry = LocalDateTime.of(2026, 1, 12, 9, 0);

        showTicket(lot.park(new Motorcycle("M-100"), entry));
        showTicket(lot.park(new Car("C-200"), entry));
        showTicket(lot.park(new Truck("T-300"), entry));

        try {
            lot.park(new Car("C-201"), entry);
        } catch (IllegalStateException exception) {
            System.out.println(exception.getMessage());
        }

        Payment payment = lot.checkout("C-200", entry.plusMinutes(75));
        System.out.println("Pago de " + payment.getTicket().getVehicle().getPlate()
                + ": $" + payment.getAmount());
        showTicket(lot.park(new Car("C-201"), entry.plusMinutes(76)));
    }

    private static void showTicket(Ticket ticket) {
        System.out.println(ticket.getVehicle().getPlate() + " -> " + ticket.getSpot().getNumber());
    }
}
