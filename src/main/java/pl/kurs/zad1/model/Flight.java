package pl.kurs.zad1.model;

import pl.kurs.zad1.model.exceptions.ExceedPremiumSeatsException;
import pl.kurs.zad1.model.exceptions.ExceedStandardSeatsException;
import pl.kurs.zad1.model.exceptions.OverweightFlightException;

import java.time.LocalDateTime;
import java.util.Arrays;

public class Flight {
    private final String source;
    private final String destination;
    private final LocalDateTime departureDateAndTime;
    private final Airplane airplane;
    private final Passenger[] standardPassengers;
    private final Passenger[] premiumPassengers;

    public Flight(Builder builder) {
        this.source = builder.source;
        this.destination = builder.destination;
        this.departureDateAndTime = builder.departureDateAndTime;
        this.airplane = builder.airplane;
        this.standardPassengers = copyPassengers(builder.standardPassengers, builder.standardPassengersCounter);
        this.premiumPassengers = copyPassengers(builder.premiumPassengers, builder.premiumPassengersCounter);
    }

    private Passenger[] copyPassengers(Passenger[] passengers, int size) {
        Passenger[] copyOfPassengers = new Passenger[size];
        for (int i = 0; i < size; i++) {
            copyOfPassengers[i] = new Passenger(passengers[i]);
        }
        return copyOfPassengers;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public LocalDateTime getDepartureDateAndTime() {
        return departureDateAndTime;
    }

    public Airplane getAirplane() {
        return airplane;
    }

    public Passenger[] getStandardPassengers() {
        return copyPassengers(standardPassengers, standardPassengers.length);
    }

    public Passenger[] getPremiumPassengers() {
        return copyPassengers(premiumPassengers, premiumPassengers.length);
    }

    public static Builder create(String source, String destination, LocalDateTime departureDateAndTime) {
        Builder builder = new Builder();
        builder.source = source;
        builder.destination = destination;
        builder.departureDateAndTime = departureDateAndTime;
        return builder;
    }

    @Override
    public String toString() {
        double premiumSeatsOccupancy = airplane.getPremiumSeats() > 0 ? 100.0 * premiumPassengers.length / airplane.getPremiumSeats() : 0.0;
        double standardSeatsOccupancy = airplane.getStandardSeats() > 0 ? 100.0 * standardPassengers.length / airplane.getStandardSeats() : 0.0;

        double totalWeight = 0.0;
        for (Passenger p : premiumPassengers) {
            totalWeight += p.getWeight();
        }
        for (Passenger p : standardPassengers) {
            totalWeight += p.getWeight();
        }

        double overweightRatio = airplane.getCapacityInKilos() > 0 ? 100.0 * totalWeight / airplane.getCapacityInKilos() : 0.0;

        StringBuilder premiumNames = new StringBuilder();
        for (int i = 0; i < premiumPassengers.length; i++) {
            if (i > 0) {
                premiumNames.append(", ");
            }
            premiumNames.append(premiumPassengers[i].getSurname());
        }

        StringBuilder standardNames = new StringBuilder();
        for (int i = 0; i < standardPassengers.length; i++) {
            if (i > 0) {
                standardNames.append(", ");
            }
            standardNames.append(standardPassengers[i].getSurname());
        }

        StringBuilder output = new StringBuilder();
        output.append("==== Flight from: ").append(source)
                .append(" to ").append(destination)
                .append(" departures on: ").append(departureDateAndTime)
                .append(" ===\nAirplane: ").append(airplane.getName())
                .append("\nPREMIUM SEATS OCCUPANCY: ").append(premiumSeatsOccupancy).append(" %")
                .append("\nPREMIUM SEAT PASSENGERS: ").append(premiumNames)
                .append("\nSTANDARD SEATS OCCUPANCY: ").append(standardSeatsOccupancy).append(" %")
                .append("\nSTANDARD SEAT PASSENGERS: ").append(standardNames)
                .append("\nOVERWEIGHT RATION: ").append(overweightRatio).append(" %");

        return output.toString();
    }

    public static class Builder {
        private String source;
        private String destination;
        private LocalDateTime departureDateAndTime;
        private Airplane airplane;

        private Passenger[] standardPassengers = new Passenger[30];
        private int standardPassengersCounter = 0;

        private Passenger[] premiumPassengers = new Passenger[30];
        private int premiumPassengersCounter = 0;

        public Builder withAirplane(Airplane airplane) {
            this.airplane = airplane;
            return this;
        }

        private Passenger[] ensureCapacity(Passenger[] passengers, int currentCounter) {
            if (currentCounter >= passengers.length) {
                Passenger[] newPassengers = new Passenger[passengers.length * 2];
                for (int i = 0; i < passengers.length; i++) {
                    newPassengers[i] = passengers[i];
                }
                return newPassengers;
            }
            return passengers;
        }

        public Builder withPassenger(Passenger passenger, SeatType seatType) {
            if (seatType == SeatType.STANDARD) {
                standardPassengers = ensureCapacity(standardPassengers, standardPassengersCounter);
                standardPassengers[standardPassengersCounter++] = passenger;
            } else {
                premiumPassengers = ensureCapacity(premiumPassengers, premiumPassengersCounter);
                premiumPassengers[premiumPassengersCounter++] = passenger;
            }
            return this;
        }

        public Flight create() throws OverweightFlightException, ExceedStandardSeatsException, ExceedPremiumSeatsException {
            if (airplane == null) {
                throw new IllegalStateException("Airplane is needed.");
            }
            if (standardPassengersCounter > airplane.getStandardSeats()) {
                throw new ExceedStandardSeatsException("Too much standard passengers for this airplane");
            }
            if (premiumPassengersCounter > airplane.getPremiumSeats()) {
                throw new ExceedPremiumSeatsException("Too much premium passenger for this plane");
            }
            double totalWeight = 0.0;
            for (int i = 0; i < standardPassengersCounter; i++) {
                totalWeight += standardPassengers[i].getWeight();
            }
            for (int i = 0; i < premiumPassengersCounter; i++) {
                totalWeight += premiumPassengers[i].getWeight();
            }
            if (totalWeight > airplane.getCapacityInKilos()) {
                throw new OverweightFlightException("Total weight of passengers is bigger than airplane capacity");
            }
            return new Flight(this);
        }


    }
}
