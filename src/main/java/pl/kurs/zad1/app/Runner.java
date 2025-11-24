package pl.kurs.zad1.app;

import pl.kurs.zad1.model.Airplane;
import pl.kurs.zad1.model.Flight;
import pl.kurs.zad1.model.Passenger;
import pl.kurs.zad1.model.SeatType;
import pl.kurs.zad1.model.exceptions.ExceedPremiumSeatsException;
import pl.kurs.zad1.model.exceptions.ExceedStandardSeatsException;
import pl.kurs.zad1.model.exceptions.OverweightFlightException;

import java.time.LocalDateTime;

public class Runner {


    public static void main(String[] args) {

        Airplane airplane = new Airplane("AIRPLANE_NAME", 500.0, 2, 2);

        Passenger p1 = new Passenger("Arkadiusz", "Nowak", 50.0);
        Passenger p2 = new Passenger("Maciej", "Dzik", 80.0);
        Passenger p3 = new Passenger("Iwona", "Głowacka", 65.0);
        Passenger p4 = new Passenger("Anna", "Kowalska", 80.0);

        try {

            Flight flight = Flight.create("SOURCE", "DESTINATION", LocalDateTime.of(2025, 11, 23, 20, 30))
                    .withAirplane(airplane)
                    .withPassenger(p1, SeatType.STANDARD)
                    .withPassenger(p2, SeatType.PREMIUM)
                    .withPassenger(p3, SeatType.PREMIUM)
                    .withPassenger(p4, SeatType.STANDARD)
                    .create();

            System.out.println(flight);

        } catch (OverweightFlightException | ExceedStandardSeatsException | ExceedPremiumSeatsException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
